package Locators;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HnadleBrowserWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        WebElement linktext=driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
        linktext.click();
       
        Set<String> windowIDs=driver.getWindowHandles();
        //approach type 1
        List<String>  windowList=new ArrayList(windowIDs);
        String parentID=windowList.get(0);
        String childID=windowList.get(1);
        driver.switchTo().window(childID);
        System.out.println(driver.getTitle());
        driver.switchTo().window(parentID);
        System.out.println(driver.getTitle());
      //Approach2
		
      		//for(String winId:windowIDs)
      		//{
      			//String title=driver.switchTo().window(winId).getTitle();
      			
      			//if(title.equals("OrangeHRM"))
      			//{
      			//System.out.println(driver.getCurrentUrl());
      			//some validation on the parent window
      		//	}	
      		//}

	}

}
