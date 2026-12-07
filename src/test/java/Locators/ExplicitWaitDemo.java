package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	  WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
	  driver.get("https://www.demoblaze.com/index.html");
	  driver.manage().window().maximize();
	 WebElement link=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Sign up']")));
	 link.click();
	 WebElement textusername=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='sign-username']")));
	 textusername.sendKeys("xyz01@gmail.com");
	 WebElement textpassword=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='sign-password']")));
	 textpassword.sendKeys("xyz@123#");
	 WebElement button=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Sign up']")));
	 button.click();
	}

}
