package Locators;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("https://demo.nopcommerce.com/");
      driver.manage().window().maximize();
    //1) full page screenshot
      /* TakesScreenshot ts=(TakesScreenshot)driver;
      File sourceFile=ts.getScreenshotAs(OutputType.FILE);
       File targetFile=new File(System.getProperty("user.dir")+"\\Screenshots\\fullPage.png");
       sourceFile.renameTo(targetFile);//copy sourcefile to target file
       */
      //2) capture the screenshot of specific section
   /*  WebElement featuredProducts=driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
     File sourceFile=featuredProducts.getScreenshotAs(OutputType.FILE);
     File targetFile=new File(System.getProperty("user.dir")+"\\\\Screenshots\\featuredproducts.png");
     sourceFile.renameTo(targetFile);
    */ 
    //3) capture the screenshot of webelement
      WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
      File sourceFile = logo.getScreenshotAs(OutputType.FILE);
      File targetFile=new File(System.getProperty("user.dir")+"\\Screenshots\\logo.png");
      sourceFile.renameTo(targetFile);
      
      
       
       
	}

}
