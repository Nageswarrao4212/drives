package Locators;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlertsPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.get("https://the-internet.herokuapp.com/javascript_alerts");
       driver.manage().window().maximize();
       //Normal alert with Ok button
       driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
       Alert myAlert=driver.switchTo().alert();
       Thread.sleep(2000);
       myAlert.accept();
       String result=driver.findElement(By.xpath("//p[@id='result']")).getText();
       System.out.println(result);
       if(result.contains("You successfully clicked an alert")) {
    	   System.out.println("Test case passed ");
       }
       else {
    	   System.out.println("Test case failed");
       }
       Thread.sleep(3000);
       //Confirm alert with OK and Cancel button
       driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
       Alert confirmAlert=driver.switchTo().alert();
       Thread.sleep(2000);
        confirmAlert.accept();
        // confirmAlert.dismiss();
       String confirmResult=driver.findElement(By.xpath("//p[@id='result']")).getText();
       System.out.println(confirmResult);
       if(confirmResult.contains("You clicked: Ok")) {
    	   System.out.println("Test case passed for Confirm Alert");
       }
       else {
    	   System.out.println("Test case failed for Confrim Alert");
       }
       Thread.sleep(2000);
       //Prompt alert with ok and Cancel button 
       driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
       Alert promptAlert=driver.switchTo().alert();
       Thread.sleep(2000);
       System.out.println("Text message on prompt alert box..."+promptAlert.getText());
       Thread.sleep(1000);
       promptAlert.sendKeys("Welcome to Seleninium...");
       Thread.sleep(1000);
       promptAlert.accept();
       String promptResult=driver.findElement(By.xpath("//p[@id='result']")).getText();
       System.out.println("Prompt alert result is..."+promptResult);
       if(promptResult.contains("Welcome to Seleninium...")) {
    	   System.out.println("Test case passed for Prompt Alert");
       }
       else {
    	   System.out.println("Test case failed for Prompt Alert...");
       }
       
       
       
       
       
	}

}
