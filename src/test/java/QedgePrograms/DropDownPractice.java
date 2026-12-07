package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDownPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
     driver.manage().window().maximize();     
     driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys("Admin");
     driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("Qedge123!@#");
     driver.findElement(By.xpath("//input[@name='Submit']")).click();
     WebDriverWait  mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
     mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[normalize-space()='PIM']"))).click();
     mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='menu_pim_Configuration']"))).click();
     List<WebElement> options=driver.findElements(By.xpath("//a[contains(text(),'Configuration')]/following-sibling::ul//a"));
     for(WebElement opt:options) {
    	 System.out.println(opt.getText());
     }
	}
}
