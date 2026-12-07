package Locators;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.manage().window().minimize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeAsyncScript("document.body.style.zoom='50%'");//set zoom level 50%
        Thread.sleep(2000);
        js.executeAsyncScript("document.body.style.zoom='80%'");//set zoom level 80%
        Thread.sleep(3000);
	}

}
