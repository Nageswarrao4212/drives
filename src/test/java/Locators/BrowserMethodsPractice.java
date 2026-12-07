package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserMethodsPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://chandanachaitanya.github.io/selenium-practice-site/?languages=Java&enterText=");
        driver.manage().window().maximize();
        WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(50));
        WebElement buttonlink=mywait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='win1']")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", buttonlink
        );
        Thread.sleep(3000);        
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].click();", buttonlink
		);
		//driver.close(); // close single browser window where ever the driver is focused
        driver.quit();//close all the browser windows.
        
	}

}
