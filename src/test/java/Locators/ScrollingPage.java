package Locators;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//Scroll down the page by pixel number
		//js.executeScript("window.scrollBy(0,1500)", " ");//this element will scroll down the page till it reaches 1500 pixels
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		//Scroll the page till the element is visible
		//WebElement ele=driver.findElement(By.xpath("//h2[normalize-space()='Community poll']"));	
		//js.executeScript("arguments[0].scrollIntoView();", ele);
	    //System.out.println(js.executeScript("return window.pageYOffset;"));
		//3) scroll page till end of the page.
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));
        Thread.sleep(5000);
        //scrolling up to initial position
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}

}
