package Locators;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindowsPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://sauce-demo.myshopify.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.findElement(By.xpath("//a[@class='facebook ']")).click();
        Thread.sleep(2000);
        Set<String> windowIDs=driver.getWindowHandles();
        List<String> windowList=new ArrayList<String>(windowIDs);
        String parentWindowID=windowList.get(0);
    
        String childWindowID=windowList.get(1);
        driver.switchTo().window(childWindowID);
        System.out.println(driver.getTitle());
        String parentId=windowList.get(0);
        driver.switchTo().window(parentId);
        System.out.println(driver.getTitle());
        
        
      
	}

}
