package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsBlaxeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Launching Chrome Driver
         WebDriver driver=new ChromeDriver();
         driver.get("https://www.demoblaze.com/index.html");
         //Locators id
        // WebElement logo=driver.findElement(By.id("nava"));
        // boolean status=logo.isDisplayed();
        // System.out.println("Display status : "+status);
         
         //Locators name
         driver.manage().window();
        // WebElement link=driver.findElement(By.linkText("Contact"));
        // link.click();
        // WebElement searchbox=driver.findElement(By.xpath("//*[@id=\"recipient-email\"]"));
      //   WebElement searchbox=driver.findElement(By.id("recipient-email"));
         try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
       //  searchbox.sendKeys("xyzkontade01@gmail.com");
        // searchbox=driver.findElement(By.id("recipient-name"));
         //searchbox.sendKeys("XYZ");
         //searchbox=driver.findElement(By.id("message-text"));
        // searchbox.sendKeys("I have some issue regarding the product...");
        // WebElement button=driver.findElement(By.xpath("//*[@id=\"exampleModal\"]/div/div/div[3]/button[2]"));
        // button.click();         
         //classnames
        // List<WebElement>  headerlinks=driver.findElements(By.className("nav-item"));
        // System.out.println(headerlinks.size());
         
         //tagnames
        // List<WebElement> links=driver.findElements(By.tagName("a"));
         //System.out.println("Total links in the webpage is : "+links.size());
         //Total no of images
        // List<WebElement> img=driver.findElements(By.tagName("img"));
        // System.out.println("Total no of images in this webpage is : "+img.size());
         WebElement productlink=driver.findElement(By.linkText("Samsung galaxy s6"));
         productlink.click();
         try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
         WebElement addcartbutton =driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a"));
         addcartbutton.click();
         try {
 			Thread.sleep(2000);
 		} catch (InterruptedException e) {
 			// TODO Auto-generated catch block
 			e.printStackTrace();
 		}
         driver.switchTo().alert().accept();
         WebElement cartlink= driver.findElement(By.linkText("Cart"));
         cartlink.click();
         try {
  			Thread.sleep(2000);
  		} catch (InterruptedException e) {
  			// TODO Auto-generated catch block
  			e.printStackTrace();
  		}
         WebElement Productname= driver.findElement(By.xpath("//td[contains(text(),'Samsung galaxy s6')]"));
         if(Productname.isDisplayed()) {
        	 System.out.println("✅ Product successfully added to the cart...");
         }
         else {
        	 System.out.println("❌ Product not found in cart! ");       
        	 }
         try {
   			Thread.sleep(2000);
   		} catch (InterruptedException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
         
         
         
         
         //
         
	}

}
