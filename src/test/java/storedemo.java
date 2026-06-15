import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class oxdoleads {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://storedemo.testdino.com/");
    }
    @Test
    public void login() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement shopNow = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-testid='hero-shop-now']")));
        shopNow.click();
        Assertions.assertTrue(driver.getCurrentUrl().contains("products"));
    }

    @Test
    public void addcart(){
        login();
        driver.findElement(
                By.xpath("//input[@data-testid='all-products-search-input']")).sendKeys("Rode NT1-A Condenser Mic");

    }

}
