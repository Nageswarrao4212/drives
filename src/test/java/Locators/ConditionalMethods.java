package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		//isDisplayed()
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Display status of the element : "+logo.isDisplayed());
		WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd=driver.findElement(By.xpath("//input[@value='F'][@name='Gender']"));
		
		System.out.println("Before selected...");
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		System.out.println("After selecting male radio button: ");
		male_rd.click();
		System.out.println(male_rd.isSelected());
		System.out.println(female_rd.isSelected());
		System.out.println("After selecting female...");
        female_rd.click();
        System.out.println(male_rd.isSelected());
        System.out.println(female_rd.isSelected());
        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        boolean status=driver.findElement(By.xpath("//label[normalize-space()='First name:']")).isDisplayed();
        if(status) {
        WebElement textbox=driver.findElement(By.xpath("//input[@id='FirstName' or @fdprocessedid='f60wvn']"));
        boolean textboxstatus=textbox.isEnabled();
        if(textboxstatus) {
        	textbox.sendKeys("ABC");
        }
        else {
        	System.out.println(textboxstatus);
        }
        }
       status=driver.findElement(By.xpath("//label[normalize-space()='Last name:']")).isDisplayed();
       if(status) {
    	   WebElement textboxlastname=driver.findElement(By.xpath("//input[@id='LastName' and @name='LastName']"));
    	   boolean textboxlast_status=textboxlastname.isEnabled();
           if(textboxlast_status) {
        	   textboxlastname.sendKeys("DEF");
           }
           else {
        	   System.out.println("textboxlast_status");
           }
       }
		WebElement textbox_email=driver.findElement(By.xpath("//input[@id='Email']"));
		boolean textboxemail_status= textbox_email.isEnabled();
		if(textboxemail_status) {
			textbox_email.sendKeys("Abcdef01@gmail.com");
		}
		else {
			System.out.println( textboxemail_status);
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement text_companyname=driver.findElement(By.xpath("//input[@id='Company']"));
		boolean companyname_status=text_companyname.isEnabled();
		if(companyname_status) {
			text_companyname.sendKeys("HDC");
		}
		else {
			System.out.println(companyname_status);
		}
		boolean newsletterstatus=driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("News letter checkbos status:"+newsletterstatus );  //true
		WebElement text_password=  driver.findElement(By.xpath("//input[contains(@name,'Pas')]"));
        boolean pass_status=text_password.isEnabled();
        if(pass_status) {
        	text_password.sendKeys("akarsh@123#");
        }
        else {
        	System.out.println(pass_status);
        }
        WebElement text_confpassword= driver.findElement(By.xpath("//input[starts-with(@id,'Conf')]"));
        boolean confpass_status=text_confpassword.isEnabled();
        if(confpass_status) {
        	text_confpassword.sendKeys("akarsh@123#");
        }
        else {
        	System.out.println(pass_status);
        }
       WebElement button= driver.findElement(By.xpath("//button[text()='Register']"));
       boolean button_status=button.isEnabled();
       if(button_status) {
    	   button.click();
       }
       else {
    	   System.out.println( button_status);
       }
	}

}
