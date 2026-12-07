package DataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//Excel File--->Workbook--->Sheets--->Rows----Cells
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet= workbook.createSheet("TestData");
        XSSFRow row=sheet.createRow(0);
        row.createCell(0).setCellValue("Java");
        row.createCell(1).setCellValue("19");
        row.createCell(2).setCellValue("Automation");
        XSSFRow row2=sheet.createRow(1);
        row2.createCell(0).setCellValue("Selenium");
        row2.createCell(1).setCellValue("20");
        row2.createCell(3).setCellValue("Automation");
        XSSFRow row3=sheet.createRow(2);
        row3.createCell(0).setCellValue("Manual Testing");
        row3.createCell(1).setCellValue("21");
        row3.createCell(2).setCellValue("Jira");
        workbook.write(file);
        workbook.close();
        file.close();  		
	}

}
