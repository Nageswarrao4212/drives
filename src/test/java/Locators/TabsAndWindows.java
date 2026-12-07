package Locators;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          WebDriver driver=new ChromeDriver();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
          driver.get("https://demo.nopcommerce.com/");
         // driver.switchTo().newWindow(WindowType.TAB);//From Selenium 4.x -it will open new tab and also switch to the new tab and also focus in new tabv
          driver.switchTo().newWindow(WindowType.WINDOW);//Opens in new browser...
          driver.get("https://orangehrm.com/");
          
          
          
          

          
	}

}
