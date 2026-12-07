package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPaginationTable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.opencartmarketplace.com/d1/oc_demo/demo_2/admin/?utm_source=chatgpt.com");
        driver.manage().window().maximize();
        WebElement username=driver.findElement(By.xpath("//input[@name='username']"));
        username.clear();
        username.sendKeys("demo");
        WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
        password.clear();
        password.sendKeys("demo");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
      //close window if it is available
        List<WebElement> closeButtons =
                driver.findElements(By.xpath("//button[contains(@class,'btn-close')]"));

        if (!closeButtons.isEmpty()) {
            closeButtons.get(0).click();
        }
        driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click(); 
        driver.findElement(By.xpath("//ul[@id='collapse5']//a[contains(text(),'Customers')]")).click();
        String text=driver.findElement(By.xpath("//div[contains(text(),'Pages')]")).getText();
        int total_pages=Integer.parseInt(text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1));
        //clicking on each page and retrieving data from each page
        for(int p=1;p<=total_pages;p++) {
        	if(p>1) {
        		WebElement activePages=driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
        		activePages.click();
        		Thread.sleep(5000);
        	}
        	int rows=driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr")).size();
        	for(int r=1;r<=rows;r++) {
        		String customerName=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[2]")).getText();
        		String email=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr[1]/td[3]")).getText();
        		String customergroup=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr[1]/td[4]")).getText();
        		String status=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr[1]/td[5]")).getText();
        		System.out.println("customerName"+" \t"+email+"\t"+customergroup+"\t"+status);
        	}
        }
	}

}
