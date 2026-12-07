package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesPractice4 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
       driver.manage().window().maximize();
       driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys("Admin");
       driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("Qedge123!@#");
       driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
       Thread.sleep(2000);
       driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
       driver.findElement(By.xpath("//a[normalize-space()='Add Employee']")).click();
       driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Satish");
       driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Rao");
       String employeeId= driver.findElement(By.xpath("//input[@id='employeeId']")).getAttribute("value");
       driver.findElement(By.xpath("//input[@id='btnSave']")).click();
       Thread.sleep(2000);
       driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
       driver.findElement(By.xpath("//input[@id='empsearch_id']")).sendKeys(employeeId);
       driver.findElement(By.xpath("//input[@id='searchBtn']")).click();
       Thread.sleep(1000);
       List<WebElement> resultRows=driver.findElements(By.xpath("//table[@id='resultTable']//tr"));
       int rowSize=resultRows.size();
       boolean empIdFound=false;
       for(int r=1;r<rowSize;r++) {
    		   String resEmpid=driver.findElement(By.xpath("//table[@id='resultTable']//tr["+r+"]/td[2]")).getText(); 
    	    if(resEmpid.equals(employeeId)) {
    	    	empIdFound=true;
    	    	break;
       }
       
	}
       if(empIdFound) {
    	   System.out.println("Test Case Passed");
       }
       else {
    	   System.out.println("Test Case Failed");
       }
	
	}
}
