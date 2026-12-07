package Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedmessageonscreen {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://demo.nopcommerce.com/");
        Thread.sleep(5000);
       // driver.manage().window().maximize();
        String act_title=driver.getTitle();
        System.out.println(act_title);
        if(act_title.equals("nopCommerce demo store. Home page title")) {
        	System.out.println("Test Passed");
	    }
        else {
        	System.out.println("Test Failed...");
        }
        driver.quit();
        
	}

}
