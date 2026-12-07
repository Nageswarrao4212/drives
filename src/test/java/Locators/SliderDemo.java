package Locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        driver.manage().window().maximize();
        WebElement minimum_slider=driver.findElement(By.xpath("//div[@class='price-range-block']//span[1]"));
        System.out.println("Default Location of the min-slider is"+ minimum_slider.getLocation());//(59,250)
        Actions act=new Actions(driver);
        act.dragAndDropBy(minimum_slider, 100, 0).perform();
        System.out.println("Location of the min_slider after moving is : "+minimum_slider.getLocation());
	}
}
