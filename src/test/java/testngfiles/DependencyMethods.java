package testngfiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
	WebDriver driver;
	@Test(priority=1)
	void openApp() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Thread.sleep(3000);
        String title=driver.getTitle();
        System.out.println("Title:"+title);
        if(title.contains("OrangeHRM")) {
        	Assert.assertTrue(true);
        	System.out.println("Application opened successfully...");
        }
        else {
        	Assert.assertTrue(false);
        }
	}
	@Test(priority=2,dependsOnMethods={"openApp"})
	void login() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		System.out.println("Login is successfull...");
	}
    // 3️⃣ Search Employee (FAIL intentionally)
    @Test(priority=3,dependsOnMethods= {"login"}) 
	void search() throws InterruptedException {
    	driver.findElement(By.xpath("//span[text()='PIM']")).click();

        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
                .sendKeys("Linda");


		Assert.assertTrue(false);
		System.out.println("Search Completed");
	}
    // 4️⃣ Advanced Search (depends on login + search)
  @Test(priority=4,dependsOnMethods= {"login","search"})
    void advsearch() {
    	 System.out.println("Advanced Search Executed");

         Assert.assertTrue(true);

    }
  // 5️⃣ Logout (depends only on login)
  @Test(priority = 5, dependsOnMethods = {"login"})
  void logout() throws InterruptedException {

      Thread.sleep(2000);
      driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
      Thread.sleep(1000);

      driver.findElement(By.xpath("//a[text()='Logout']")).click();

      Assert.assertTrue(true);

      System.out.println("Logout Successful");
  }


}
