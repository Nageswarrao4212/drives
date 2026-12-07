package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentDynamicPaginationTable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		List<WebElement> pages=driver.findElements(By.xpath("//ul[@id='pagination']//li"));
		int total_pages=pages.size();
		for(int p=1;p<=total_pages;p++) {
		   if(p>1) {
			   WebElement active_pages=driver.findElement(By.xpath("//ul[@id='pagination']//*[text()="+p+"]"));
			   active_pages.click();
			   Thread.sleep(3000);
		   }
		   int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
		   for(int r=1;r<=rows;r++) {
			   int id=Integer.parseInt(driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[1]")).getText());
			   String name=driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[2]")).getText();
			   String Price=driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[3]")).getText();
			   driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td[4]//input[@type='checkbox']")).click();
			   System.out.println(id+" \t"+name+"\t"+Price+"\t");
		   }
		}

	}

}
