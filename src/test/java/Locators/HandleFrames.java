package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		//Frame1
	    WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	    driver.switchTo().frame(frame1);
	    driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Common");
	    driver.switchTo().defaultContent();
	    //Frame 2
	    WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
	    driver.switchTo().frame(frame2);
	    driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Welcome to frame 2");
	    driver.switchTo().defaultContent();
	    //Frame 3
	    WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	    driver.switchTo().frame(frame3);
	    driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Welcome to Frame 3");
	    //switch to inner frame of part 3
	    driver.switchTo().frame(0);//switch to inner frame
	    driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();
	}

}
