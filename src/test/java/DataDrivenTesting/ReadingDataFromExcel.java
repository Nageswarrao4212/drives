package DataDrivenTesting;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Iterator;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.eventusermodel.ReadOnlySharedStringsTable;
import org.apache.poi.xssf.eventusermodel.XSSFReader;
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler;
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler.SheetContentsHandler;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

public class ReadingDataFromExcel {

    // Small contract:
    // Inputs: args -> [path] [sheetName] [maxRows] [outPath|- for stdout] [--no-stream (optional)]
    // By default prints to stdout (simple) but uses SAX streaming for scalability.

    public static void main(String[] args) throws IOException {
        // Diagnostic mode: print environment info and whether streaming class is loadable
        if (args != null) {
            for (String a : args) {
                if ("--diag".equalsIgnoreCase(a) || "-diag".equalsIgnoreCase(a)) {
                    runDiagnostics();
                    return;
                }
            }
        }

        String path = (args != null && args.length > 0)
                ? args[0]
                : System.getProperty("user.dir") + "\\testdata\\data.xlsx";
        // Default sheetName to empty so the code processes the first sheet when none provided
        String sheetName = (args != null && args.length > 1) ? args[1] : "";
        int maxRows = -1; // default: process all rows. Pass a positive number to limit.
        if (args != null && args.length > 2) {
            try {
                maxRows = Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid maxRows argument, using default: " + maxRows);
            }
        }
        // outPath: if missing or '-' then print to stdout
        String outPath = null;
        if (args != null && args.length > 3) {
            if (!"-".equals(args[3]) && !"stdout".equalsIgnoreCase(args[3])) {
                outPath = args[3];
            }
        }

        boolean useStream = true; // default to streaming for scalability
        // allow passing '--no-stream' to force POI XSSFWorkbook (not recommended)
        if (args != null) {
            for (String a : args) {
                if ("--no-stream".equalsIgnoreCase(a) || "-no-stream".equalsIgnoreCase(a)) {
                    useStream = false;
                }
            }
        }

        File f = new File(path);
        if (!f.exists()) {
            System.out.println("File not found: " + path);
            return;
        }

        // Ensure output directory exists if writing to file
        if (outPath != null) {
            File outFile = new File(outPath);
            File parent = outFile.getParentFile();
            if (parent != null && !parent.exists()) {
                if (!parent.mkdirs()) {
                    System.out.println("Unable to create output directory: " + parent.getAbsolutePath());
                    return;
                }
            }
        }

        System.out.println("Input: " + path + "   Sheet: " + sheetName + "   Out: " + (outPath == null ? "STDOUT" : outPath)
                + "   maxRows: " + maxRows + "   streaming: " + useStream);

        if (useStream) {
            try {
                processWithSaxStreaming(path, sheetName, maxRows, outPath);
            } catch (StopProcessingException spe) {
                // graceful stop due to maxRows reached
                System.out.println("Stopped early after reaching maxRows.");
            } catch (Throwable t) {
                System.err.println("Streaming processing failed with exception. Falling back to XSSFWorkbook mode.\nException: " + t);
                t.printStackTrace(System.err);
                try {
                    processWithXSSFWorkbook(path, sheetName, maxRows, outPath);
                } catch (Throwable t2) {
                    System.err.println("Fallback XSSFWorkbook also failed: " + t2);
                    t2.printStackTrace(System.err);
                    throw new IOException("Both streaming and fallback processing failed", t2);
                }
            }
        } else {
            processWithXSSFWorkbook(path, sheetName, maxRows, outPath);
        }

        System.out.println("Done.");
    }

    private static void runDiagnostics() {
        System.out.println("=== Diagnostic info ===");
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java vendor: " + System.getProperty("java.vendor"));
        long maxMemory = Runtime.getRuntime().maxMemory();
        System.out.println("Max JVM memory (bytes): " + maxMemory + " (~" + (maxMemory / (1024 * 1024)) + " MB)");
        try {
            Class.forName("org.apache.poi.openxml4j.opc.OPCPackage");
            System.out.println("OPCPackage class: AVAILABLE");
        } catch (ClassNotFoundException cnf) {
            System.out.println("OPCPackage class: NOT FOUND (poi-ooxml missing at runtime)");
        }
        try {
            Class.forName("org.apache.poi.xssf.eventusermodel.XSSFReader");
            System.out.println("XSSFReader class: AVAILABLE");
        } catch (ClassNotFoundException cnf) {
            System.out.println("XSSFReader class: NOT FOUND (poi-ooxml missing at runtime)");
        }
        try {
            Class.forName("org.apache.poi.xssf.usermodel.XSSFWorkbook");
            System.out.println("XSSFWorkbook class: AVAILABLE");
        } catch (ClassNotFoundException cnf) {
            System.out.println("XSSFWorkbook class: NOT FOUND (poi/poi-ooxml missing at runtime)");
        }
        System.out.println("=======================");
    }

    // SAX/event-based streaming using Apache POI's XSSF event model
    private static void processWithSaxStreaming(String path, String sheetName, int maxRows, String outPath)
            throws Exception {
        try (OPCPackage pkg = OPCPackage.open(new File(path))) {
            Writer writer = null;
            boolean writerIsStdout = false;
            if (outPath == null) {
                writer = new BufferedWriter(new OutputStreamWriter(System.out));
                writerIsStdout = true;
            } else {
                writer = new BufferedWriter(new FileWriter(outPath));
            }

            try {
                XSSFReader reader = new XSSFReader(pkg);
                StylesTable styles = reader.getStylesTable();
                ReadOnlySharedStringsTable strings = new ReadOnlySharedStringsTable(pkg);

                XSSFReader.SheetIterator iter = (XSSFReader.SheetIterator) reader.getSheetsData();
                boolean sheetFound = false;
                while (iter.hasNext()) {
                    try (InputStream sheetStream = iter.next()) {
                        String currentSheetName = iter.getSheetName();
                        if (sheetName != null && !sheetName.isEmpty() && !sheetName.equals(currentSheetName)) {
                            continue;
                        }
                        sheetFound = true;

                        System.out.println("Processing sheet: " + currentSheetName);

                        DataFormatter formatter = new DataFormatter();
                        SheetContentsHandler handler = new SheetToTsv(writer, formatter, maxRows);

                        XMLReader parser = XMLReaderFactory.createXMLReader();
                        XSSFSheetXMLHandler sheetHandler = new XSSFSheetXMLHandler(styles, strings, handler, formatter, false);
                        parser.setContentHandler(sheetHandler);
                        parser.parse(new InputSource(sheetStream));

                        // If we processed the requested sheet, break
                        break;
                    }
                }

                if (!sheetFound) {
                    System.out.println("Sheet not found: " + sheetName);
                }
                writer.flush();
            } finally {
                if (!writerIsStdout) {
                    writer.close();
                }
            }
        }
    }

    // Fallback: existing XSSFWorkbook logic (keeps behavior but less scalable)
    private static void processWithXSSFWorkbook(String path, String sheetName, int maxRows, String outPath)
            throws IOException {
        Writer writer = null;
        boolean writerIsStdout = false;
        if (outPath == null) {
            writer = new BufferedWriter(new OutputStreamWriter(System.out));
            writerIsStdout = true;
        } else {
            writer = new BufferedWriter(new FileWriter(outPath));
        }

        try (FileInputStream file = new FileInputStream(path);
                XSSFWorkbook workbook = new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Sheet not found: " + sheetName);
                return;
            }

            int lastRowIndex = sheet.getLastRowNum();
            DataFormatter formatter = new DataFormatter();
            int headerCellCount = 0;
            for (int r = 0; r <= lastRowIndex; r++) {
                if (maxRows > 0 && r > maxRows) {
                    System.out.println("Reached maxRows limit (" + maxRows + ") — stopping early.");
                    break;
                }
                Row currentRow = sheet.getRow(r);
                if (currentRow == null) {
                    ((BufferedWriter) writer).newLine();
                    continue;
                }
                if (r == 0) {
                    headerCellCount = currentRow.getLastCellNum();
                }

                int rowCellCount = currentRow.getLastCellNum();
                int noOfCells = Math.max(headerCellCount, (rowCellCount <= 0 ? 0 : rowCellCount));

                StringBuilder rowBuilder = new StringBuilder();
                for (int c = 0; c < noOfCells; c++) {
                    Cell cell = currentRow.getCell(c);
                    String text = (cell == null) ? "" : new DataFormatter().formatCellValue(cell);
                    if (c > 0) {
                        rowBuilder.append('\t');
                    }
                    rowBuilder.append(text);
                }

                ((BufferedWriter) writer).write(rowBuilder.toString());
                ((BufferedWriter) writer).newLine();

                if (r > 0 && r % 1000 == 0) {
                    System.out.println("Processed rows: " + r);
                    ((BufferedWriter) writer).flush();
                }
            }
            ((BufferedWriter) writer).flush();
        } finally {
            if (!writerIsStdout) {
                writer.close();
            }
        }
    }

    // Helper: convert column name (e.g., "A", "BC") to zero-based index
    private static int nameToColumn(String name) {
        int column = -1;
        for (int i = 0; i < name.length(); ++i) {
            int c = name.charAt(i) - 'A';
            column = (column + 1) * 26 + c;
        }
        return column;
    }

    // Runtime exception used to stop SAX processing early
    private static class StopProcessingException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }

    // SheetContentsHandler implementation that writes TSV rows to BufferedWriter
    private static class SheetToTsv implements SheetContentsHandler {
        private final Writer writer;
        private final DataFormatter formatter;
        private final int maxRows;
        private int rowCount = 0;
        private StringBuilder rowBuilder;
        private int currentCol = 0;

        SheetToTsv(Writer writer, DataFormatter formatter, int maxRows) {
            this.writer = writer;
            this.formatter = formatter;
            this.maxRows = maxRows;
        }

        @Override
        public void startRow(int rowNum) {
            rowBuilder = new StringBuilder();
            currentCol = 0;
        }

        @Override
        public void endRow(int rowNum) {
            try {
                writer.write(rowBuilder.toString());
                writer.write(System.lineSeparator());
                if (rowNum > 0 && rowNum % 1000 == 0) {
                    if (writer instanceof BufferedWriter) {
                        ((BufferedWriter) writer).flush();
                    }
                    System.out.println("Processed rows: " + rowNum);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            rowCount++;
            if (maxRows > 0 && rowCount > maxRows) {
                throw new StopProcessingException();
            }
        }

        @Override
        public void cell(String cellReference, String formattedValue, XSSFComment comment) {
            // cellReference like 'A1' - extract column letters
            if (cellReference == null) {
                if (currentCol > 0) rowBuilder.append('\t');
                rowBuilder.append(formattedValue == null ? "" : formattedValue);
                currentCol++;
                return;
            }
            String colLetters = cellReference.replaceAll("\\d", "");
            int colIndex = (colLetters.length() > 0) ? nameToColumn(colLetters) : currentCol;
            // fill missing columns with empty strings
            while (currentCol < colIndex) {
                if (currentCol > 0) rowBuilder.append('\t');
                rowBuilder.append("");
                currentCol++;
            }
            if (currentCol > 0) rowBuilder.append('\t');
            rowBuilder.append(formattedValue == null ? "" : formattedValue);
            currentCol++;
        }

        @Override
        public void headerFooter(String text, boolean isHeader, String tagName) {
            // not needed
        }
    }
}