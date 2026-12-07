package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		WebElement frame=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame);
		//driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Welcome to frame5");
		driver.findElement(By.linkText("https://a9t9.com")).click();
		driver.switchTo().frame(frame);
		driver.switchTo().frame(0);
		WebElement logo=driver.findElement(By.xpath("img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']"));
		boolean status=logo.isDisplayed();
		if(status) {
			System.out.println("Logo is present ....");
		}
		else {
			System.out.println("Logo is not present...");
		}
	}

}
