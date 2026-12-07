package Locators;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AiIntegration {

	public static void main(String[] args) {
		WebDriver driver = null;
		try {
			// Create ChromeDriver (Selenium Manager will handle driver binary for supported Selenium versions)
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			// Navigate to OrangeHRM demo site
			driver.get("https://opensource-demo.orangehrmlive.com/");
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			// Wait for username field then enter credentials
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");
			// Click the login button (submit)
			driver.findElement(By.cssSelector("button[type='submit']")).click();
			
			// Wait until the dashboard page loads (URL contains 'dashboard' or the dashboard header appears)
			wait.until(ExpectedConditions.or(
				ExpectedConditions.urlContains("dashboard"),
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']"))
			));
			
			// Ensure Screenshots folder exists in project root and save a screenshot
			Path screenshotsDir = Paths.get("Screenshots");
			try {
				Files.createDirectories(screenshotsDir);
			} catch (IOException e) {
				System.err.println("Failed to create Screenshots directory: " + e.getMessage());
			}
			
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			Path target = screenshotsDir.resolve("orangehrm_login.png");
			try {
				Files.copy(src.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
				System.out.println("Saved screenshot to: " + target.toAbsolutePath());
			} catch (IOException e) {
				System.err.println("Failed to save screenshot: " + e.getMessage());
			}
			
			System.out.println("Login flow completed successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (driver != null) {
				driver.quit();
			}
		}
	}

}