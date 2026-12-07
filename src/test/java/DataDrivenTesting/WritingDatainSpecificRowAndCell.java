package DataDrivenTesting;

import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDatainSpecificRowAndCell {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		 //Excel File--->Workbook--->Sheets--->Rows----Cells
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_random.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Sheet1");
		XSSFRow row=sheet.createRow(0);
		XSSFCell cell=row.createCell(4);
		cell.setCellValue("Java");
		workbook.write(file);
		workbook.close();
        file.close();
        System.out.println("File is created...");
	}
}
