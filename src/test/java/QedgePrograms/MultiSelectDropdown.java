package QedgePrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get("https://chromatechacademy.net/selenium-practice/");
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     WebElement multiDrpCourse=driver.findElement(By.xpath("//body/div[@class='row mx-0']/div/fieldset[@class='m-5']/select[1]"));
     Select drpCourse=new Select(multiDrpCourse);
     drpCourse.selectByVisibleText("CSS");
     drpCourse.selectByValue("Jquery");
     drpCourse.selectByVisibleText("Bootstrap 4");
     drpCourse.deselectByVisibleText("Jquery");
	}

}
