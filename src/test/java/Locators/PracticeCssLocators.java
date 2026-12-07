package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeCssLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//tagname with id
		driver.findElement(By.cssSelector("a#login2")).click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//tagname with classname woth attribute
		driver.findElement(By.cssSelector("input.form-control[id='loginusername']")).sendKeys("xyzkonuru01@gmail.com");
		//tagname with attribute
		driver.findElement(By.cssSelector("input[id='loginpassword']")).sendKeys("12345");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//Use Of Selectorhub for below css selector as i couldnt able to find tge attribute value so took help of selector hub
		driver.findElement(By.cssSelector("button[onclick='logIn()']")).click();
		
		
		
		

	}

}
