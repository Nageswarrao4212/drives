package Locators;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://demo.nopcommerce.com/");//accepts url only in string format.
		driver.navigate().to("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());//https://demo.nopcommerce.com/
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());//https://www.demoblaze.com/index.html
		
		//URL myurl=new URL("https://demo.nopcommerce.com/");
				//driver.navigate().to(myurl);
		driver.navigate().refresh();
	}
}
