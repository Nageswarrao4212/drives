package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get("http://demo.guru99.com/test/drag_drop.html");
       driver.manage().window().maximize();
       WebElement bank=driver.findElement(By.xpath("//li[@id='credit2']//a"));
       WebElement account=driver.findElement(By.xpath("//ol[@id='bank']//li"));
       WebElement debitamtfiveThousand=driver.findElement(By.xpath("//li[@id='fourth']//a"));
       WebElement debitamt=driver.findElement(By.xpath("//ol[@id='amt7']//li"));
       WebElement sales=driver.findElement(By.xpath("//li[@id='credit1']//a"));
       WebElement creditaccount=driver.findElement(By.xpath("//ol[@id='loan']//li"));
       WebElement creditamtfiveThousand=driver.findElement(By.xpath("//li[@id='fourth']//a"));
       WebElement creditAmt=driver.findElement(By.xpath("//ol[@id='amt8']//li"));
      Actions act=new Actions(driver);
      act.dragAndDrop(bank, account).build().perform();
      act.dragAndDrop(debitamtfiveThousand, debitamt).build().perform();
      act.dragAndDrop(sales, creditaccount).build().perform();
      act.dragAndDrop(creditamtfiveThousand, creditAmt).build().perform();
    //Verifying the Perfect! message.		
  	if(driver.findElement(By.xpath("//a[contains(text(),'Perfect')]")).isDisplayed())							
       	{		
           	System.out.println("Perfect Displayed !!!");					
       	}
  		else
       	{
          	System.out.println("Perfect not Displayed !!!");					
       	}

	}

}
