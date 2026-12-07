package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//WebElement searchbox=driver.findElement(By.cssSelector("input#small-searchterms"));
	//searchbox.sendKeys("Electronics");
	
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirt");
		//If we want to verify before using css selctor whther it is locating correct element or not then in inspect of the element type the css locator then we will check whether it is able to loacate element or not
		//CTRL+F
		//tagname with classname
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-Shirt");
		//tagname with attribute
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Trouser");
		//tagname with class and attribute
		driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("Electronics");
	}

}
