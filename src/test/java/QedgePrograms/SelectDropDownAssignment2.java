package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownAssignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("https://www.amazon.com/");
      driver.manage().window().maximize();
      WebElement drpCategory=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
      Select drpElements=new Select(drpCategory);
      List<WebElement> drpOptions=drpElements.getOptions();
      drpElements.selectByIndex(drpOptions.size()-1);
	}

}
