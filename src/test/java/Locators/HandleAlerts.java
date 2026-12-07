package Locators;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	    WebDriver driver=new ChromeDriver();
	    driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	    driver.manage().window().maximize();
	    //normal alert
	    //driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
	   // Thread.sleep(1000);
	   // Alert myalert=driver.switchTo().alert();
	   // myalert.accept();
	    
	    //confirmation alert myalert
	   // driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
	  //  Thread.sleep(1000);
	 //   Alert confrmalert=driver.switchTo().alert();
	   // confrmalert.accept();
	  //  confrmalert.dismiss();
	    //3)Prompt alert
	    driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
        Alert promptalert=driver.switchTo().alert();
        Thread.sleep(1000);
        System.out.println("Text message on the prompt alert is : "+promptalert.getText());
        promptalert.sendKeys("Hi Selenium alert .");
        Thread.sleep(1000);
        promptalert.accept();
        String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
        if(res.contains("Hi")) {
        	System.out.println("Test passed");
        }
        else {
        	System.out.println("Test failed");
        }
	    
	    
	}

}
