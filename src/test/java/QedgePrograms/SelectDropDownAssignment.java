package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ebay.com");
        driver.manage().window().maximize();
        WebElement dropdown=driver.findElement(By.xpath("//select[@id='gh-cat']"));
        Select drpCategory=new Select(dropdown);
     //   drpCategory.selectByIndex(1);
        List<WebElement> dropDownList=drpCategory.getOptions();
        drpCategory.selectByIndex(dropDownList.size()-1);        
        
	}

}
