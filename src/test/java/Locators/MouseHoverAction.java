package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opencartdemo.purnachand.com/?utm_source=chatgpt.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
        WebElement desktops=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
        WebElement mac = driver.findElement(By.xpath("//a[normalize-space()='Mac']"));
        Actions act=new Actions(driver);
        //MouseHover
        act.moveToElement(desktops).moveToElement(mac).build().perform();
        
	}

}
