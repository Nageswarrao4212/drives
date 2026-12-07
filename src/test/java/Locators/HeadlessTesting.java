package Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");  
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://s1.opencartbot.net/?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		String act_title=driver.getTitle();		
		System.out.println(act_title);
		if(act_title.equals("EN Demo Store")) {
			System.out.println("Test Passed...");
		}
		else {
			System.out.println("Test Failed....");
		}
		driver.quit();
	}
}
