package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesPractice1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.get("https://www.railyatri.in/time-table");
     driver.manage().window().maximize();
     Thread.sleep(1000);
     List<WebElement> rows=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr"));
     int rowCount=rows.size();
     List<WebElement> cols=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr/th"));
     int colCount=cols.size();
     String col1Heading=driver.findElement(By.xpath("//table[@class='timetable_table__4hbNj']//tr[1]/th[1]")).getText();
     String col2Heading=driver.findElement(By.xpath("//table[@class='timetable_table__4hbNj']//tr[1]/th[2]")).getText();
     System.out.println(col1Heading+" "+col2Heading);
     for(int r=1;r<rowCount;r++) {
    	 for(int c=1;c<=2;c++) {
    	   
    			 String cellValue = driver.findElement(
    					    By.xpath("//table[@class='timetable_table__4hbNj']//tr[" + r + "]//td[" + c + "]")
    					).getText();
    			 System.out.print(cellValue + "    ");
    		 }
    	 System.out.println();
    		
    	 }
     }
	}


