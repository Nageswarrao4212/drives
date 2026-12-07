package Locators;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalMethodsPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.navigate().to("https://www.qapractice.com/practice-different-ui-elements");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     //URL myurl=new URL("https://www.qapractice.com/practice-different-ui-elements");
     //driver.navigate().to(myurl);
     driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
     Thread.sleep(2000);
     driver.navigate().back();
     System.out.println(driver.getCurrentUrl());
     Thread.sleep(2000);
     driver.navigate().forward();
     System.out.println(driver.getCurrentUrl());
	}

}
