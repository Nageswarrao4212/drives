package Locators;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/#main");
       driver.manage().window().maximize();
       try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       //xpath with inner text - text()
       driver.findElement(By.xpath("//a[text()='Register']")).click();
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter gender (Male/Female): ");
       String genderChoice = sc.nextLine();
       try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       if(genderChoice.equalsIgnoreCase("Male")) {
    	   //Xpath with single attribute
    	   WebElement radiobutton=driver.findElement(By.xpath("//input[@value='M']"));
    	   radiobutton.click();
    	   System.out.println("Male option is selected");
       }
       else if(genderChoice.equalsIgnoreCase("Female")) {
    	   //xpath with multiple attributes
           WebElement radiobutton=driver.findElement(By.xpath("//input[@value='F'][@id='gender-female']"));
           radiobutton.click();
           System.out.println("Female option is selected");
       }
       try {
		Thread.sleep(6000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       
       //xpath with 'and' and  'or' operators
      driver.findElement(By.xpath("//input[@id='FirstName' or @fdprocessedid='yonpik']")).sendKeys("PQR");
      driver.findElement(By.xpath("//input[@id='LastName' and @name='LastName']")).sendKeys("UVW");
      driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("pqruvw01@gmail.com");
      try {
  		Thread.sleep(1000);
  	} catch (InterruptedException e) {
  		// TODO Auto-generated catch block
  		e.printStackTrace();
  	}
      driver.findElement(By.xpath("//input[@id='Company' or @name='Company']")).sendKeys("xyz");
     // WebElement checkbox=driver.findElement(By.xpath("//input[@id='Newsletter' and @name='Newsletter']"));
     // checkbox.click();
      //xpath with contains()
      driver.findElement(By.xpath("//input[contains(@name,'Pas')]")).sendKeys("xyz@12#");
      //xpath with starts-with
      driver.findElement(By.xpath("//input[starts-with(@id,'Conf')]")).sendKeys("xyz@12#");
      
      try {
		Thread.sleep(1000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
      driver.findElement(By.xpath("//button[text()='Register']")).click();
      
	}
}
