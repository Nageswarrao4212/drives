package Locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleFramesAssignmentPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();
        WebElement frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
        driver.switchTo().frame(frame5);
        driver.findElement(By.xpath("//a[normalize-space()='https://a9t9.com']")).click();
        // Check frames inside current frame
        /*List<WebElement> frames = driver.findElements(By.tagName("iframe"));

        System.out.println("Number of iframes: " + frames.size());

        for (WebElement frame : frames) {
            System.out.println("Frame name: " + frame.getAttribute("name"));
            System.out.println("Frame ID: " + frame.getAttribute("id"));
            System.out.println("Frame src: " + frame.getAttribute("src"));
        */
	WebDriverWait wait = new WebDriverWait(
		    driver,Duration.ofSeconds(10)
		);

		WebElement logo = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//a[@id='logo']//img")
		    )
		);

		// Verify logo
		if (logo.isDisplayed()) {
		    System.out.println("Logo is Displayed...");
		} else {
		    System.out.println("Logo is not displayed...");
		}

		// Return to main page
		driver.switchTo().defaultContent();
        
	}

}
