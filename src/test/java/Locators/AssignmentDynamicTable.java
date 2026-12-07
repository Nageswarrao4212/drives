package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentDynamicTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		driver.findElement(By.xpath("//a[contains(@href,'viewAdminModule')]")).click();
		int rows = driver.findElements(By.xpath("//div[@role='table']//div[contains(@class,'oxd-table-card')]")).size();
		System.out.println("Username"+"\t"+"User Role"+"\t");
		for(int r=1;r<=rows;r++) {
			String userName = driver.findElement(By.xpath("(//div[@class='oxd-table-body']/div")).getText();
			String userRoles = driver.findElement(By.xpath("(//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div//div[3]//div")).getText();
			System.out.println(userName+"\t"+userRoles);	
		}
	}

}
