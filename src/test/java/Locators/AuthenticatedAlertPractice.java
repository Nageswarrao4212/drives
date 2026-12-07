package Locators;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatedAlertPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
          WebDriver driver=new ChromeDriver();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
          driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
          driver.manage().window().maximize();
         driver.findElement(By.xpath("//button[normalize-space()='Click Me'][@onclick='myPromp()']")).click();
         Alert promptAlert=driver.switchTo().alert();
         System.out.println("Text message on prompt alert box.."+promptAlert.getText());
         Thread.sleep(2000);
         promptAlert.sendKeys("Welcome to seleniumPractice....");
         //promptAlert.accept();
         promptAlert.dismiss();
         
         
         
         
          
	}

}
