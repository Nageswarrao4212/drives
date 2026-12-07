package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get("https://testautomationpractice.blogspot.com/");
       driver.manage().window().maximize();
      WebElement Source=driver.findElement(By.xpath("//div[@id='draggable']"));
      WebElement destination=driver.findElement(By.xpath("//div[@id='droppable']"));
      Actions act=new Actions(driver);
      act.dragAndDrop(Source, destination).perform();
	}

}
