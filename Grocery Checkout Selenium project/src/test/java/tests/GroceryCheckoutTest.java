package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.GroceryPage;
import utilities.DriverFactory;

public class GroceryCheckoutTest {

    private WebDriver driver;
    private GroceryPage groceryPage;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.createDriver();

        groceryPage = new GroceryPage(driver);

        groceryPage.openWebsite();

        System.out.println("FreshMart website opened");
    }

    @Test(priority = 1)
    public void verifyCartAndTotal() {

        groceryPage.addProduct("X");
        groceryPage.addProduct("Y");
        groceryPage.addProduct("X");

        Assert.assertEquals(
            groceryPage.getQuantity("X"), "2",
            "Rice quantity should be 2"
        );

        Assert.assertTrue(
            groceryPage.getTotal().contains("150"),
            "Cart total should be Rs.150"
        );

        System.out.println("Cart and total verification passed");
    }

    @Test(priority = 2)
    public void verifySuccessfulCheckout() {

        groceryPage.addProduct("X");
        groceryPage.addProduct("Y");

        groceryPage.enterCustomerDetails(
            "Student",
            "9876543210",
            "Hyderabad, India",
            "Cash on Delivery"
        );

        groceryPage.placeOrder();

        String result = groceryPage.getConfirmation();

        Assert.assertTrue(
            result.contains("Order Placed Successfully"),
            "Order confirmation should appear"
        );

        Assert.assertTrue(
            result.contains("₹90"),
            "Order total should be Rs.90"
        );

        System.out.println("Successful checkout verification passed");
    }

    @Test(priority = 3)
    public void verifyEmptyCartCheckout() {

        groceryPage.enterCustomerDetails(
            "Student",
            "9876543210",
            "Hyderabad, India",
            "Cash on Delivery"
        );

        groceryPage.placeOrder();

        groceryPage.acceptAlert();

        Assert.assertTrue(
            groceryPage.isCartEmpty(),
            "Cart should remain empty"
        );

        System.out.println("Empty cart validation passed");
    }

    @Test(priority = 4)
    public void verifyMandatoryNameValidation() {

        groceryPage.addProduct("X");

        groceryPage.enterCustomerDetails(
            "",
            "9876543210",
            "Hyderabad, India",
            "Cash on Delivery"
        );

        Assert.assertFalse(
            groceryPage.isCustomerNameValid(),
            "Customer name should be mandatory"
        );

        System.out.println("Mandatory name validation passed");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
