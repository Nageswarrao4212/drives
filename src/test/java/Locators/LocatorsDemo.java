package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class LocatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		//Launch chrome browser
		ChromeDriver driver=new ChromeDriver(options);
		driver.get(" https://demo.opencart.com/");
		//try {
	//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement searchbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));
		//searchbox.sendKeys("MacBook");
		//}catch(Exception e) {
			//e.printStackTrace();
		//}
		//Locator name 
		//WebElement searchbox=driver.findElement(By.name("search"));
		//searchbox.sendKeys("MacBook");
//Locator id
		WebElement logo=driver.findElement(By.id("logo"));
		boolean status=logo.isDisplayed();
		
		// boolean status=driver.findElement(By.id("logo")).isDisplayed();
		System.out.println(status);
		//locator linktext , partial linktext
		driver.findElement(By.linkText("Laptops & Notebooks")).click();
		driver.findElement(By.partialLinkText("tops")).click();
		//classnames
	List<WebElement> headerLinks=driver.findElements(By.className("list-inline-item"));
     System.out.println(headerLinks.size());
     
     //tagnames
      List<WebElement> links=driver.findElements(By.tagName("a"));
      System.out.println(links.size());
      //No of images
      List<WebElement> img=driver.findElements(By.tagName("img"));
      System.out.println(img.size());
      
      
     
		
	}

}
