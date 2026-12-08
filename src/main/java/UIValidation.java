
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class UIValidation {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("http://localhost:8000");

            System.out.println("Page Title: " + driver.getTitle());

            System.out.println("User ID displayed: " +
                driver.findElement(By.id("userId")).isDisplayed());

            System.out.println("Password displayed: " +
                driver.findElement(By.id("password")).isDisplayed());

            System.out.println("Confirm Password displayed: " +
                driver.findElement(By.id("confirmPassword")).isDisplayed());

            System.out.println("Name displayed: " +
                driver.findElement(By.id("name")).isDisplayed());

            System.out.println("Email displayed: " +
                driver.findElement(By.id("email")).isDisplayed());

            System.out.println("Country displayed: " +
                driver.findElement(By.id("country")).isDisplayed());

            System.out.println("Register button enabled: " +
                driver.findElement(By.cssSelector("button[type='submit']")).isEnabled());

        } finally {
            driver.quit();
        }
    }
}
