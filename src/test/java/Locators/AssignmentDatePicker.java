package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentDatePicker {
       
	static void selectPreviousDate(WebDriver driver,String requiredYear,String requiredMonth,String requiredDate) {
		//select year
		while(true) {
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(currentYear.equals(requiredYear)) {
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();//previous
		}
		//select month
		WebElement drpMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select drpMonthEle=new Select(drpMonth);
		drpMonthEle.selectByVisibleText(requiredMonth);
		//select date
		List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement dt:allDates) {
			if(dt.getText().equals(requiredDate)) {
				dt.click();
				break;
			}
		}
	}
	 static void selectFutureDate(WebDriver driver,String requiredYear,String requiredMonth,String requiredDate) {
		 while(true) {
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				if(currentYear.equals(requiredYear)) {
					break;
				}
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();//next
			}
			//select month
			WebElement drpMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
			Select drpMonthEle=new Select(drpMonth);
			drpMonthEle.selectByVisibleText(requiredMonth);
			//select date
			List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
			for(WebElement dt:allDates) {
				if(dt.getText().equals(requiredDate)) {
					dt.click();
					break;
				}
			}
	 }
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get(" https://dummy-tickets.com/buyticket");
	    driver.manage().window().maximize();
	   // 2) Click on Both
	    driver.findElement(By.xpath("//a[text()='Both']")).click();
	   // 3) Select round trip
	    driver.findElement(By.xpath("//input[@name='flightfh' and @value='roundtripfh']")).click();
	    Thread.sleep(5000);
	    //4) Under Flight,  select From, To, Departure, Return
	    
	    driver.findElement(By.xpath("(//input[@name='source[]'])[5]")).sendKeys("Ind");
		Thread.sleep(3000);
		
		List<WebElement> from=driver.findElements(By.xpath("//div[@class='suggestion-block']//p"));	
			System.out.println(from.size());	
		for(int i=0;i<from.size();i++) {
			System.out.println(from.get(i).getText());
			
			WebElement parent = from.get(i).findElement(By.xpath(".."));
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", parent);
	        break;		
		}
		driver.findElement(By.xpath("(//input[@name='destination[]'])[5]")).sendKeys("Ch");
		Thread.sleep(3000);
		List<WebElement> to =
			    driver.findElements(By.xpath("(//div[@class='suggestion-block'])[last()]//p"));
		
		for(int i=0;i<to.size();i++) {
			System.out.println(to.get(i).getText());
			
			WebElement parent = to.get(i).findElement(By.xpath(".."));
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", parent);
	        break;		
		}
		Thread.sleep(2000);
		//expected data - departure
				String requiredyear="2026";
				String requiredmonth="Jul";
				String requireddate="10";
				//departure date
//open datepicker
				driver.findElement(By.xpath("(//input[@placeholder='Departure Date'])[5]")).click();
				//selectPreviousDate(driver,requiredyear, requiredmonth,requireddate);
				selectFutureDate(driver,requiredyear,requiredmonth,requireddate);
				Thread.sleep(2000);
				//returndate
				driver.findElement(By.xpath("(//input[@placeholder='Return Date'])[2]")).click();
				selectFutureDate(driver,"2027","Jan","10");
				Thread.sleep(2000);
				// type city
				driver.findElement(By.xpath("(//input[@name='city[]'])[3]")).sendKeys("ban");

				// wait a bit for suggestions
				Thread.sleep(3000);

				// click FIRST suggestion directly (NO LIST)
				WebElement firstCity =
				        driver.findElement(By.xpath("(//ul[@class='suggestions-cities-list']//li)[1]"));

				((JavascriptExecutor) driver)
				        .executeScript("arguments[0].click();", firstCity);
				Thread.sleep(2000);

				//check-in
				
				driver.findElement(By.xpath("(//input[@placeholder='Check In Date'])[3]")).click();
				selectPreviousDate(driver,"2026","Jul","10"); 
				//check-out
				driver.findElement(By.xpath("(//input[@placeholder='Check Out Date'])[3]")).click();
				selectFutureDate(driver,"2027","Jan","10");
				Thread.sleep(2000);
			     driver.findElement(By.xpath("//form[@id='both_round']//input[@value='Buy Dummy Ticket']")).click();
			     Thread.sleep(2000);
			     //validation
			     String title=driver.findElement(By.xpath("//div[@class='before_title']")).getText();
			     if(title.equals("Booking Details")) {
			    	 System.out.println("Test Case Passed");
			     }
			     else {
			    	 System.out.println("Test Case Failed");
			     }

			
////*[@id="both_round"]/div[1]/div[1]/input
	   
	}	    
	    
}


