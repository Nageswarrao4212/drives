package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.railyatri.in/time-table");
		driver.manage().window().maximize();
		Thread.sleep(1000);
        List<WebElement> rows=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr"));
        int rowCount=rows.size();
        System.out.println("Total no of rows in the table is "+rowCount);
        List<WebElement> cols=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr[1]/th"));
        int colCount=cols.size();
        System.out.println("Total no of columns in the table is "+colCount);
	}

}
