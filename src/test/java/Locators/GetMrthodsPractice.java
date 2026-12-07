package Locators;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMrthodsPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        String title=driver.getTitle();
        System.out.println(title);
        //driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource());
        String windowId=driver.getWindowHandle();
        System.out.println("The Window ID Of Current Browser window is : "+windowId);
        driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
        Set<String> windowIds=driver.getWindowHandles();
        System.out.println(windowIds);
        
        
        
        
        
        
	}

}
