import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class blazeDemo {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com/");
    }

    @Test
    public void bookingFlightTest() throws InterruptedException {

        Select dropdown;
        // Departure City
        dropdown = new Select(driver.findElement(By.name("fromPort")));
        dropdown.selectByVisibleText("Portland");

        // Destination City
        dropdown = new Select(driver.findElement(By.name("toPort")));
        dropdown.selectByVisibleText("London");

        // Find Flights
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Choose First Flight
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        // Passenger Details
        driver.findElement(By.id("inputName")).sendKeys("Sana");
        driver.findElement(By.id("address")).sendKeys("Test Address");
        driver.findElement(By.id("city")).sendKeys("Malappuram");
        driver.findElement(By.id("state")).sendKeys("Kerala");
        driver.findElement(By.id("zipCode")).sendKeys("12345");
        driver.findElement(By.id("creditCardNumber")).sendKeys("12345678910");
        driver.findElement(By.id("nameOnCard")).sendKeys("Sana P");
        driver.findElement(By.id("rememberMe")).click();
        driver.findElement(By.cssSelector("input[type='submit']")).click();

        Assertions.assertTrue(driver.getPageSource().contains("Thank you"), "Booking Failed");


    }

//    @AfterEach
//    public void tearDown() {
//        driver.quit();
//    }
}