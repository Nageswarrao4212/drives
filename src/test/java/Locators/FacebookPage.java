package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Simple Page Object for Facebook login used by examples/tests.
 */
public class FacebookPage {

    private final WebDriver driver;
    private final By email = By.id("email");
    private final By pass = By.id("pass");
    private final By loginBtn = By.name("login");
    private final String url = "https://www.facebook.com/";

    public FacebookPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(url);
    }

    public void login(String user, String password) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(user);
        driver.findElement(pass).clear();
        driver.findElement(pass).sendKeys(password);
        driver.findElement(loginBtn).click();
    }
}
