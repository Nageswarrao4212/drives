package Locators;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
          WebDriver driver=new ChromeDriver();
          driver.get("https://mypage.rediff.com/login/dologin\r\n");
          driver.manage().window().maximize();
         // driver.findElement(By.xpath("//input[@id='txtlogin']")).sendKeys("ramkonchada01@gmail.com");
          driver.findElement(By.xpath("//input[@id='pass_box']")).sendKeys("Ram@123#");
          driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
          Thread.sleep(1000);
          Alert myalert=driver.switchTo().alert();
          myalert.accept();
	}

}
