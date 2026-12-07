package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       driver.manage().window().maximize();
       Thread.sleep(1000);     
       //name
       driver.findElement(By.name("username")).sendKeys("Admin");
       driver.findElement(By.name("password")).sendKeys("admin123");
    WebElement logo=driver.findElement(By.className("orangehrm-login-branding"));
    boolean status=logo.isDisplayed();
    if(status) {
    	System.out.println(status);
    }
    else {
    	System.out.println("Logo is not displayed");
    }
    Thread.sleep(1000);   
    WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Login']"));
    button.click();
    Thread.sleep(3000);   
    List<WebElement> menulinks=driver.findElements(By.tagName("a"));
    System.out.println("Total menu items links "+menulinks.size());
    for(WebElement menuitems:menulinks) {
    	System.out.println("Menu items are"+menuitems.getText());
    }
    Thread.sleep(3000); 
     driver.findElement(By.linkText("PIM")).click();
     Thread.sleep(3000); 
     driver.findElement(By.partialLinkText("Adm")).click();
     
     
	}

}
