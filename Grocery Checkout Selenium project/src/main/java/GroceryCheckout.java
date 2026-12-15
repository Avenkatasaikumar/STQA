import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GroceryCheckout {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            driver.get("http://localhost:8000");

            wait.until(ExpectedConditions.titleContains("FreshMart"));

            System.out.println("FreshMart website opened successfully");

            // Add Rice
            driver.findElement(
                    By.xpath("//div[@data-product='X']//button")
            ).click();

            // Add Milk
            driver.findElement(
                    By.xpath("//div[@data-product='Y']//button")
            ).click();

            // Add Rice again
            driver.findElement(
                    By.xpath("//div[@data-product='X']//button")
            ).click();

            // Verify Rice quantity
            WebElement riceQuantity = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("quantity-X")
                    )
            );

            System.out.println("Rice quantity: " + riceQuantity.getText());

            // Verify total
            WebElement total = driver.findElement(By.id("total"));

            System.out.println("Cart " + total.getText());

            if (!total.getText().contains("150")) {
                throw new AssertionError("Incorrect cart total");
            }

            // Checkout details
            driver.findElement(By.id("customer-name"))
                    .sendKeys("Student");

            driver.findElement(By.id("customer-phone"))
                    .sendKeys("9876543210");

            driver.findElement(By.id("customer-address"))
                    .sendKeys("Hyderabad, India");

            driver.findElement(By.id("payment-method"))
                    .sendKeys("Cash on Delivery");

            // Place order
            driver.findElement(By.id("place-order")).click();

            // Verify confirmation
            WebElement confirmation = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("order-confirmation")
                    )
            );

            if (!confirmation.getText().contains(
                    "Order Placed Successfully")) {
                throw new AssertionError("Order confirmation missing");
            }

            System.out.println("\n" + confirmation.getText());
            System.out.println("\nGrocery Checkout Test PASSED");

        } catch (Exception e) {

            System.out.println("Grocery Checkout Test FAILED");
            e.printStackTrace();

        } finally {
            driver.quit();
        }
    }
}
