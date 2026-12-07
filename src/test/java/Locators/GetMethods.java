package Locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
		//get(url) - opens the url on the browser
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 driver.manage().window().maximize();
		 try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//getTitle() - returns title of the page
          String title=driver.getTitle();
          System.out.println(title);
        //getCurrentUrl() - returns URL of the page
          System.out.println(driver.getCurrentUrl());
        //getPageSource()- returns source code of the page
        System.out.println(driver.getPageSource());
      //getWindowHandle() - returns ID of the single Browser window and changes dynamically for everytime we load the page.
       String windowId= driver.getWindowHandle();
       System.out.println("Window ID : "+windowId);//780B4D2AC4E8888C0F6C636D6A720749
                                                   //780B4D2AC4E8888C0F6C636D6A720749
       try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
     //getWindowHandles() - retuns ID's of the multiple browser windows

       driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();//// this will opens new browser window
       Set<String> windowIds=driver.getWindowHandles();
       System.out.println(windowIds);
       


          
		 
		 

	}

}
