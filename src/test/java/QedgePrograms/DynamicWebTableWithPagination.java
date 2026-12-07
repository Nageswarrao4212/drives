package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTableWithPagination {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        int noOfPages=driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
        System.out.println("Total no of pages in the table is "+noOfPages);
        List<WebElement> cols=driver.findElements(By.xpath("//table[@id='productTable']//th"));
        int colCount=cols.size();
        for(int c=1;c<=colCount;c++) {
        	String colHeading=driver.findElement(By.xpath("//table[@id='productTable']//th["+c+"]")).getText();
        	System.out.print(colHeading+" ");
        }
        System.out.println();
        for(int p=1;p<=noOfPages;p++) {
          WebElement activePage=driver.findElement(By.xpath("//ul[@id='pagination']//li["+p+"]"));
          activePage.click();
          Thread.sleep(2000);
        List<WebElement> rows=driver.findElements(By.xpath("//table[@id='productTable']//tr"));
        int rowCount=rows.size();
      
        for(int r=1;r<rowCount;r++) {
        	for(int c=1;c<=colCount;c++) {
        		String cellValue=driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]/td["+c+"]")).getText();
        		if(c==4) {
        			driver.findElement(
        	                By.xpath("//table[@id='productTable']//tr["+r+"]/td[4]/input")
        	            ).click();
        		}
        		System.out.print(cellValue+" ");
        		
        	}
        	System.out.println();
        }
        }
	}

}
