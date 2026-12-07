package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {

	   static void selectFutureDate(WebDriver driver,String year,String month,String date) {
		 //select month & year
			while(true) {
				String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				if(currentMonth.equals(month) && currentYear.equals(year)) {
					break;
				}
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();//next
				//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//previous
			}
			//select date
			List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
			for(WebElement dt:allDates) {
				if(dt.getText().equals(date)) {
					dt.click();
					break;
				}
			}
	   }
	   static void selectPreviousDate(WebDriver driver,String year,String month,String date) {
		   while(true) {
				String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				if(currentMonth.equals(month) && currentYear.equals(year)) {
					break;
				}
				//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();//next
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//previous
			}
			//select date
			List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
			for(WebElement dt:allDates) {
				if(dt.getText().equals(date)) {
					dt.click();
					break;
				}
			}
	   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		//switch to frame
		driver.switchTo().frame(0);
		//Method 1 using sendKeys() method
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("04/05/2026");
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();//opens date picker
		String year="2026";
		String month="January";
		String date="10";
		//selectFutureDate(driver,year,month,date);
		selectPreviousDate(driver,year,month,date);
	}

}
