package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocatorsPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.get("https://www.qapractice.com/practice-ecommerece-website");
     driver.manage().window().maximize();
     //xpath with single attribute
     driver.findElement(By.xpath("//input[@id='ecom-search']")).sendKeys("Laptop Pro");
    //xpqath with multiple attribute
    // driver.findElement(By.xpath("//input[@id='ecom-search'][@type='search']")).sendKeys("WireLess Mouse");
     //xpath with 'and' and 'or' operator
    // driver.findElement(By.xpath("//input[@id='ecom-search' and @type='search']")).sendKeys("Keyboard RGB");
   //  driver.findElement(By.xpath("//input[@id='ecom-search' or @type='xyz']")).sendKeys("Mango Drink");
     //xpath with text()
     Thread.sleep(2000); 
     driver.findElement(By.xpath("//img[@alt='Laptop Pro']")).click();
     Thread.sleep(2000); 
     WebElement qty=driver.findElement(By.xpath("//input[@type='number']"));
     qty.clear();
     qty.sendKeys("2");
     Thread.sleep(2000); 
     driver.findElement(By.xpath("//button[normalize-space()='Add to Cart']")).click();
     Thread.sleep(2000); 
     driver.findElement(By.xpath("//button[@id='ecom-cart-button']")).click();
     Thread.sleep(2000); 
     WebElement text=driver.findElement(By.xpath("//div[normalize-space()='Laptop Pro - $1200 x 2']"));
     if(text.getText().equals("Laptop Pro - $1200 x 2")){
    	 System.out.println("Product is  added to cart successfully...");
     }
     else {
    	 System.out.println("Product is not added to cart successfully");
     }
     
    // WebElement total=driver.findElement(By.xpath("//div[@class='fw-bold']"));
     

     
     
     
     
     
     
	}

}
