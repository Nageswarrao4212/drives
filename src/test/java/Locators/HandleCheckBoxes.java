package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//select specific checkbox
	//	driver.findElement(By.xpath("//input[@id='tuesday']")).click();
		//total number of checkboxes
	//List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
	//System.out.println(checkboxes.size());
	//select all the checkboxes
	//for(int i=0;i<checkboxes.size();i++) {
		//checkboxes.get(i).click();
	//}
	//for(WebElement checkbox:checkboxes) {
		//checkbox.click();
	//}
	//Select last 3 checkboxes
			// total Number of checkboxes-how many checkboxes to be selected= startign index
			//7-3= 4 ( startign index)
    //  for(int i=4;i<checkboxes.size();i++) {
    	 //checkboxes.get(i).click();
     // }
//	Select first 3 checkboxes
	//for(int i=0;i<3;i++) {
		//checkboxes.get(i).click();
	//}
	//Select first 2 checkboxes
	//for(int i=0;i<2;i++) {
		//checkboxes.get(i).click();
	//}
	//try {
		//Thread.sleep(4000);
	//} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
	//}
	//clear/Uncheck checkboxes
	//for(int i=0;i<checkboxes.size();i++) {
		//if(checkboxes.get(i).isSelected()) {
		//checkboxes.get(i).click();
	//}
	//}
	//for(WebElement checkbox : checkboxes) {
		//if(checkbox.isSelected()) {
			//checkbox.click();
		//}
	//}
	//try {
		//Thread.sleep(4000);
	//} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
	//}
		
	WebElement male_radiobutton=driver.findElement(By.xpath("//input[@id='male']"));
	WebElement female_radiobutton=driver.findElement(By.xpath("//input[@id='female']"));
	if(male_radiobutton.isDisplayed() && male_radiobutton.isEnabled() && female_radiobutton.isDisplayed() && female_radiobutton.isEnabled()) {
		 male_radiobutton.click();
	    System.out.println("Male selected: " +  male_radiobutton.isSelected());
	    try { Thread.sleep(2000); } catch (Exception e) {}
	    female_radiobutton.click();
	    System.out.println("Female selected: " + female_radiobutton.isSelected());
	    System.out.println("Male selected after switching: " +  male_radiobutton.isSelected());
	}
	}
	}

