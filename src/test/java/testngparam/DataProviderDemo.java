package testngparam;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	WebDriver driver;
	@BeforeClass
     void setup() {
    	 driver=new ChromeDriver();
    	 driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     }
	@Test(dataProvider="dp") 
	void testlogin(String email,String password) throws InterruptedException {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(3000);
		boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		System.out.println(status);
		if(status) {
			driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
			driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[text()='Logout']")).click();
		    Assert.assertTrue(true);	
		}
		else {
			Assert.fail();
		}
}
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	@DataProvider(name="dp")
	Object[][] loginData(){
		Object[][] data= {
				{"qatester456@example.com","QaTest@123"},
				{"abc@gmail.com", "test123"},
				{"xyz@gmail.com", "test012"},
				{"john@gmail.com", "test@123"},
				{"johncanedy@gmail.com", "test"},
		};
		return data;
	}
}
