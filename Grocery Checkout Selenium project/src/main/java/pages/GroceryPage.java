package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GroceryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By total = By.id("total");
    private final By confirmation = By.id("order-confirmation");

    public GroceryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openWebsite() {
        driver.get("http://localhost:8000");
        wait.until(ExpectedConditions.titleContains("FreshMart"));
    }

    public void addProduct(String id) {
        driver.findElement(
            By.xpath("//div[@data-product='" + id + "']//button")
        ).click();
    }

    public String getQuantity(String id) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("quantity-" + id)
            )
        ).getText();
    }

    public String getTotal() {
        return driver.findElement(total).getText();
    }

    public void enterCustomerDetails(
            String name, String phone,
            String address, String payment) {

        driver.findElement(By.id("customer-name")).sendKeys(name);
        driver.findElement(By.id("customer-phone")).sendKeys(phone);
        driver.findElement(By.id("customer-address")).sendKeys(address);

        Select paymentSelect = new Select(
            driver.findElement(By.id("payment-method"))
        );

        paymentSelect.selectByValue(payment);
    }

    public void placeOrder() {
        driver.findElement(By.id("place-order")).click();
    }

    public String getConfirmation() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(confirmation)
        ).getText();
    }

    public boolean isCustomerNameValid() {
        return (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                "return document.getElementById('customer-name').checkValidity();"
            );
    }

    public boolean isCartEmpty() {
        return driver.findElement(By.id("cart-items"))
            .getText().contains("Your cart is empty");
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}
