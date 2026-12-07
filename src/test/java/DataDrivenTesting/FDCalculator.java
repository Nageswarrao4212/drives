package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
       driver.manage().window().maximize();
       //\testdata\caldata.xlsx
       String filePath=System.getProperty("user.dir")+"\\testdata\\caldata.xlsx";
       int rowcount=ExcelUtils.getRowCount(filePath, "Sheet1");
       for(int r=1;r<=rowcount;r++) {
    	   String princ=ExcelUtils.getCellData(filePath, "Sheet1",r,0);
    	   String rateOfInterest=ExcelUtils.getCellData(filePath, "Sheet1", r, 1);
    	   String period1=ExcelUtils.getCellData(filePath, "Sheet1", r, 2);
    	   String period2=ExcelUtils.getCellData(filePath, "Sheet1", r, 3);
    	   String frequency=ExcelUtils.getCellData(filePath, "Sheet1", r, 4);
    	   String expMaturityValue=ExcelUtils.getCellData(filePath, "Sheet1", r, 5);
    	 //2) pass above data into application
    	   driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(princ);
    	   driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateOfInterest);
    	   driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period1);
    	   Select periodDrp=new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
    	   periodDrp.selectByVisibleText(period2);
    	   Select freqDrp=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
    	   freqDrp.selectByVisibleText("frequency");
    	   driver.findElement(By.xpath("//div[@class='CTR PT15']//a[1]")).click();
    	   String actMaturityValue=driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
    	   //validation
    	   if(Double.parseDouble(expMaturityValue)==Double.parseDouble(actMaturityValue)){
    		   System.out.println("Test Passed");
    		   ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Passed");
    		   ExcelUtils.fillGreenColor(filePath, "Sheet1",r,7);
    	   }
    	   else {
    		   System.out.println("Test Failed");
    		   ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Failed");
    		   ExcelUtils.fillRedColor(filePath, "Sheet1", r, 7);  }
    	   
    	   Thread.sleep(3000);
    	   driver.findElement(By.xpath("//div[@class='CTR PT15']//a[2]")).click();
       }
	}
}
