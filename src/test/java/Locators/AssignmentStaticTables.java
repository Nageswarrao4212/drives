package Locators;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentStaticTables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com");
		driver.manage().window().maximize();
		//2	
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select drpCountry=new Select(drpCountryEle);
		drpCountry.selectByVisibleText("Boston");
		WebElement drpCountryElem=driver.findElement(By.xpath("//select[@name='toPort']"));
		Select drpCountrydest=new Select(drpCountryElem);
		//3
		drpCountrydest.selectByVisibleText("London");
		//4	
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//5
		List<WebElement> rows=driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));
		int rowsize=rows.size();
		//6 capture prices then store in array
		String[] priceArray=new String[rowsize];
		for(int r=1;r<=rowsize;r++) {
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			priceArray[r-1]=price;
		}
	//	7-//Sort prices then find lower price value
		for(String arrValue:priceArray) {
			System.out.println(arrValue);
		}
		Arrays.sort(priceArray);
		String lowestPrice=priceArray[0];
		System.out.println("LowestPrice in the table : "+lowestPrice);
		//8-Find record in table having lower price
		for(int r=1;r<=rowsize;r++) {
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			if(price.equals(lowestPrice)) {
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[1]//input")).click();
				break;
			}
		}
		//9 - Fill the details then click on Purchase Flight button
		driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Ram");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("London");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Greenwich");
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("SouthEast London");
		driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("12345");
		WebElement drpCardtype=driver.findElement(By.xpath("//select[@id='cardType']"));
		Select drpCard=new Select(drpCardtype);
		drpCard.selectByVisibleText("American Express");
		driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("1234567810");
		driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("Ram Kakinada");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//10 - validation
        String msg=driver.findElement(By.xpath("//h1")).getText();
		
		if(msg.contains("Thank you for your purchase"))
		{
			System.out.println("Success !! Passed");
		}
		else
		{
			System.out.println("Failed");	
		}
	
		driver.quit();

		

	}

}
