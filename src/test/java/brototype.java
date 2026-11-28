import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class brototype {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://test3-app.brototype.com/signIn");
    }
    @Test
    public void login() throws InterruptedException {
        Thread.sleep(3000);  // generally avoid Thread.sleep, better to use WebDriverWait
        WebElement username = driver.findElement(By.id(":r1:"));
        username.sendKeys("8137064887");
        WebElement password = driver.findElement(By.id(":r3:"));
        password.sendKeys("Sana@123");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();
    }

    @Test
    public void invalidlogin() throws InterruptedException {
        Thread.sleep(3000);  // generally avoid Thread.sleep, better to use WebDriverWait
        WebElement username = driver.findElement(By.id(":r1:"));
        username.sendKeys("8137064000");
        WebElement password = driver.findElement(By.id(":r3:"));
        password.sendKeys("Sana123");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();
    }
}
