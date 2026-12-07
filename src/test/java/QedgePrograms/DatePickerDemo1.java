package QedgePrograms;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get("https://flights.qedgetech.com/");
       driver.manage().window().maximize();
       Thread.sleep(2000);
       
	}
	

}
