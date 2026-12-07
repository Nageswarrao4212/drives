package Locators;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowserWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		WebElement link=driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
		link.click();
		Set<String> windowIDs=driver.getWindowHandles();
		for(String winId:windowIDs) {
			String title=driver.switchTo().window(winId).getTitle();
			System.out.println(title);
			if(title.equals("Human Resources Management Software | OrangeHRM")||title.equals("Some other title "));
			{
				driver.close();
			}
		}
	}
}
