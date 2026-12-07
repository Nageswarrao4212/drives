package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSugestionDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://google.com");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
        //List<WebElement> keywordlist = driver.findElement(By.className("G43f7e")).findElements(By.tagName("li"));
        List<WebElement> options=driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
        for(WebElement opt:options) {
        	String optionWord=opt.getText();
        	if(optionWord.equalsIgnoreCase("selenium download")) {
        		opt.click();
        		break;
        	}
        }
	}

}
