package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeCheckBoxes {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();//driver.findElement(By.xpath("//input[@type='monday']")).click();
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Total checkboxes are: "+checkboxes.size());
		//select all the checkboxes
		Thread.sleep(4000);
		//for(int i=0;i<checkboxes.size();i++) {
			//checkboxes.get(i).click();
		//}
		//for(WebElement checkbox:checkboxes) {
			//checkbox.click();
	//	}
		//select last 2 checkboxes
		//for(int i=checkboxes.size()-2;i<checkboxes.size();i++) {
			//checkboxes.get(i).click();
		//}
		//select first 2 checkboxes
		/*for(int i=0;i<2;i++) {
			checkboxes.get(i).click();
		}*/
		
		Thread.sleep(5000);
		//select or unselect checkboxes
		/*for(int i=0;i<checkboxes.size();i++) {
			if(checkboxes.get(i).isSelected()) {
				checkboxes.get(i).click();//unselect the check
			}
			else {
				checkboxes.get(i).click();
			}
		}*/
		/*for(WebElement checkbox:checkboxes) {
			if(checkbox.isSelected()) {
				checkbox.click();
			}
			else {
				checkbox.click();
			}
		}*/
		//7)Select specific checkboxes randomly
		/*for(int i=0;i<checkboxes.size();i++) {
			if(i==1 || i==3 || i==6) {
				checkboxes.get(i).click();
			}
		}*/
		//8)Based on label if you want to select the checkboxes
		String weekdayName="Sunday";
	
		switch(weekdayName) {
		case "Sunday":
		      driver.findElement(By.xpath("//input[@id='sunday']")).click();
		      break;
		case  "Monday":
			   driver.findElement(By.xpath("//input[@id='monday']")).click();
			   break;
		case "Tuesday":
			  driver.findElement(By.xpath("//input[@id='tuesday']")).click();
			  break;
		case  "Wednesday":
			   driver.findElement(By.xpath("//input[@id='wednesday']")).click();
			   break;
		case  "Thursday":
			   driver.findElement(By.xpath("//input[@id='thursday']")).click();
			   break;
		case  "Friday":
			   driver.findElement(By.xpath("//input[@id='friday']")).click();
			   break;
		case  "Saturday":
			   driver.findElement(By.xpath("//input[@id='saturday']")).click();
			   break;
			   default:
				   System.out.println("Invalid weekday name");
		}
		
		}
}

	

