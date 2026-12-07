package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConditionalMethodsPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.get("https://www.qapractice.com/practice-different-ui-elements");
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.manage().window().maximize();
       WebElement logoimg=driver.findElement(By.xpath("//img[@id='ui-image']"));
       Boolean status=logoimg.isDisplayed();
       if(status) {
    	   System.out.println("The Logo is displayed ....");
       }
       else {
    	   System.out.println("The logo is not displayed");
       }




WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(10));

WebElement radio = wait.until(
        ExpectedConditions.presenceOfElementLocated(
                By.id("ui-radio-Radio 2")
        )
);

((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});", radio
);

((JavascriptExecutor) driver).executeScript(
        "arguments[0].click();", radio
);

System.out.println("Radio selected: " + radio.isSelected());


       
       
       
	}

}
