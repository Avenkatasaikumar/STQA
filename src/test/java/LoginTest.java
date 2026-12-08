
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);

        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test
    public void verifyLoginPage() {

        Assert.assertEquals(driver.getTitle(), "The Internet");

        Assert.assertTrue(
            driver.findElement(By.id("username")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("password")).isDisplayed()
        );

        System.out.println("Login Page Test Passed");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
