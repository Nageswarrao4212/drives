package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//find total no of rows
		//Approach 1 when there are multiple tables in a webpage
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		int rowsize = rows.size();
		//System.out.println(rowsize);
		//int rows=driver.findElements(By.xpath(By.tagName("tr))).size();//single table 
		//2)Find no of columns in the table
		List<WebElement> cols=driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]/th"));
		int colsize=cols.size();
		//System.out.println("No of columns : "+colsize);
		//3)Read data from specific row and specific column(EX- 5 th row and 5 th column)
		//String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText();
		//System.out.println(bookName);
		//4) read data from all the rows and colums
	//	System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		//for(int r=2;r<rowsize;r++) {
			//for(int c=1;c<=colsize;c++) {
				//String data=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			//	System.out.print(data+"\t");
			//}
		//	System.out.println();
		//}
		//5) Print book names whose author is Mukesh
		//for(int r=2;r<=rowsize;r++) {
			//String authorName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			//System.out.println(authorName);
			//if(authorName.equals("Mukesh")) {
			//	String bookName=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				//System.out.println(bookName+"    "+authorName);
			//}
		// Find total price of all the books
		int total=0;
		for(int r=2;r<=rowsize;r++) {
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total=total+Integer.parseInt(price);
		}
		System.out.println("Toal price of the books : "+total);
	}
}
