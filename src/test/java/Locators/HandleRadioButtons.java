package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRadioButtons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        WebElement male_Radiobutton=driver.findElement(By.xpath("//input[@id='male']"));
        WebElement female_Radiobutton=driver.findElement(By.xpath("//input[@id='female']"));
        if(male_Radiobutton.isDisplayed() && male_Radiobutton.isEnabled() && female_Radiobutton.isDisplayed()) {
        	male_Radiobutton.click();
        	System.out.println(male_Radiobutton.isSelected());
        	female_Radiobutton.click();
        	System.out.println(female_Radiobutton.isSelected());
        	
        }
	}

}
