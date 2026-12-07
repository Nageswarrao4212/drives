package QedgePrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablesPractice3 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.railyatri.in/time-table");
		driver.manage().window().maximize();
		List<WebElement> rows=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr"));
		int rowsize=rows.size();
		String traintobeCheck="12801";
		List<WebElement> cols=driver.findElements(By.xpath("//table[@class='timetable_table__4hbNj']//tr/th"));
		int colsize=cols.size();
		Thread.sleep(2000);
		boolean isTrainFound=false;
		for(int r=1;r<rowsize;r++) {
			for(int c=1;c<=colsize;c++) {
				String cellValue=driver.findElement(By.xpath("//table[@class='timetable_table__4hbNj']//tr["+r+"]/td["+c+"]")).getText();
				if(cellValue.equals(traintobeCheck))
				isTrainFound=true;
					break;
				}
				
			}
		
	if(isTrainFound) {
		System.out.println("Test Case Passed");
	}
	else {
		System.out.println("Test Case Failed");
	}

}
}
