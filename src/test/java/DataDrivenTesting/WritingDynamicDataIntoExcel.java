package DataDrivenTesting;

import java.io.FileOutputStream;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataIntoExcel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		 //Excel File--->Workbook--->Sheets--->Rows----Cells
        FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_dynamic.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("Sheet1");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of rows to be created....");
        int noOfRows=sc.nextInt();
        System.out.println("Enter the no of cells to be created for each row....");
        int noOfCells=sc.nextInt();
        for(int r=0;r<=noOfRows;r++) {
        	XSSFRow currentRow=sheet.createRow(r);
        	for(int c=0;c<noOfCells;c++) {
        		XSSFCell cell=currentRow.createCell(c);
        		cell.setCellValue(sc.next());
        	}
        }
        	workbook.write(file);
        	workbook.close();
            file.close();
            System.out.println("File is created...");
            
        
  
	}

}

