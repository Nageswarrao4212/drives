package Locators;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenTheLinkInNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		WebElement regLink=driver.findElement(By.xpath("//a[normalize-space()='Register']"));
		Actions act=new Actions(driver);
		//Ctrl+R
		act.keyDown(Keys.CONTROL).click(regLink).keyUp(Keys.CONTROL).perform();
		Set<String> ids=driver.getWindowHandles();
		List<String> ids1=new ArrayList(driver.getWindowHandles());
		String childWindowId=ids1.get(1);
		//Registration page
		driver.switchTo().window(childWindowId);
		driver.findElement(By.xpath("//input[@name='FirstName']")).sendKeys("Ram");
		//Home Page
		//driver.switchTo().window(ids1.get(0));
		//driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("TShirts");
	}

}
