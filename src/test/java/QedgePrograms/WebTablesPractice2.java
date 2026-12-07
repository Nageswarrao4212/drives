package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesPractice2 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.railyatri.in/time-table");
		driver.manage().window().maximize();
		List<WebElement> rows=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr"));
		int rowsize=rows.size();
		List<WebElement> cols=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr/th"));
		int colsize=cols.size();
		Thread.sleep(2000);
		for(int c=1;c<=colsize;c++) {
			String colHeading=driver.findElement(By.xpath("//table[@class='timetable_table__4hbNj']//tr/th["+c+"]")).getText();
			System.out.print(colHeading+"  ");
		}
		System.out.println();
		for(int r=1;r<rowsize;r++) {
			for(int c=1;c<=colsize;c++) {
				String cellValue=driver.findElement(By.xpath("//table[@class='timetable_table__4hbNj']//tr[" + r +"]//td[" + c + "]")).getText();
				System.out.print(cellValue+"  ");
			}
			System.out.println();
		}
	}
}
