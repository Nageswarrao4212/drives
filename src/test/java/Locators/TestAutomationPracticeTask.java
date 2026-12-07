package Locators;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAutomationPracticeTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           WebDriver driver=new ChromeDriver();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           driver.navigate().to("https://testautomationpractice.blogspot.com/");
           driver.manage().window().maximize();           
           WebElement searchbox=driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
           searchbox.sendKeys("selenium");
           driver.findElement(By.xpath("//input[@type='submit']")).click();
        List<WebElement> resultLinks=driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']//a"));
        System.out.println("Total no of size search result links "+resultLinks.size());
        for(WebElement link : resultLinks) {
        	System.out.println("Opening : "+link.getText());
        	link.click();
        }
        Set<String> windowHandles=driver.getWindowHandles();
        List<String> windowIDs=new ArrayList<>(windowHandles);
        for(String winId:windowIDs) {
        	driver.switchTo().window(winId);
        	if(driver.getTitle().contains("Selenium")) {
        		driver.close();
        		break;
        	}
        	
        }
        
	}
}
