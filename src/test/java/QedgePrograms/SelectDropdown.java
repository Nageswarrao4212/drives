package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.get("http://eaby.com");
      driver.manage().window().maximize();
      WebElement categoryDropdown=driver.findElement(By.xpath("//select[@id='gh-cat']"));
      Select drpCategory=new Select(categoryDropdown);
      List<WebElement> allOptions=drpCategory.getOptions();
      int itemCount=allOptions.size()-1;
      System.out.println("Total number of options in category dropdown is "+itemCount);
      drpCategory.selectByVisibleText("Books");
      
    /*  boolean flag=false;
      for(WebElement option:allOptions) {
    	  String optionName=option.getText();          
    	  //System.out.println(optionName);
    	  if(optionName.equals("Books")) {
    		  flag=true;
    		  break;
    	  }
    	  else {
    		flag=false;
    	  }
}
      if(flag) {
    	  System.out.println("Test Case Passed");
      }
      else {
    	  System.out.println("Test Case Failed");
      }
}
*/
}
}
