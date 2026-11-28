
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)


public class swagLabs {
    WebDriver driver;

    @BeforeEach
    public void setup(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }
//valid login
    @Test
    @Order(1)
    public void login() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

    Assertions.assertTrue(driver.getTitle().contains("Swag Labs"), "Login failed");
    }
//    Invalid login
@Test
@Order(2)
public void invalidLoginTest() {

    driver.findElement(By.id("user-name")).sendKeys("wrong_user");
    driver.findElement(By.id("password")).sendKeys("wrong_password");
    driver.findElement(By.id("login-button")).click();

    WebElement errorMsg = driver.findElement(By.className("error-message-container"));
    Assertions.assertTrue(errorMsg.isDisplayed(), "Error message not displayed for invalid login"
    );
}
//sort dropdown
@Test
@Order(3)

public void sortTest() {

    login();
    Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));
    dropdown.selectByVisibleText("Price (low to high)");
    // Re-locate dropdown
    dropdown = new Select(driver.findElement(By.className("product_sort_container")));
    String selected = dropdown.getFirstSelectedOption().getText();
    Assertions.assertEquals("Price (low to high)", selected);
}

//add to cart test
    @Test
    @Order(4)
    public void addToCartTest() {
        login();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assertions.assertEquals("1", cartCount, "Item not added to cart");
    }


//    logout
    @Test
    @Order(5)
public void logoutTest() {
    login();
    driver.findElement(By.id("react-burger-menu-btn")).click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
    logoutBtn.click();
    Assertions.assertTrue(driver.getCurrentUrl().contains("saucedemo"), "Logout failed");
}

    // 🔹 Reusable Login Method
    public void login1() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

//    @AfterEach
//    public void tearDown() {
//        driver.quit();
//    }

}
