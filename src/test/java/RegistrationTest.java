import org.testng.annotations.Listeners;

import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

@Listeners(EvidenceListener.class)
public class RegistrationTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.get("http://localhost:8000");
    }

    @Test
    public void verifyRegistrationPage() {

        Assert.assertEquals(driver.getTitle(), "New Registration");

        Assert.assertTrue(driver.findElement(By.id("userId")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("confirmPassword")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("email")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("country")).isDisplayed());

        System.out.println("Registration Page Test Passed");
    }

    @Test
    public void verifySuccessfulRegistration() {

        driver.findElement(By.id("userId")).sendKeys("Tester123");
        driver.findElement(By.id("password")).sendKeys("hello123");
        driver.findElement(By.id("confirmPassword")).sendKeys("hello123");
        driver.findElement(By.id("name")).sendKeys("Tester One");
        driver.findElement(By.id("email")).sendKeys("tester@gmail.com");
        driver.findElement(By.id("captchaInput")).sendKeys("A7K4");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String message = driver.findElement(By.id("message")).getText();

        Assert.assertEquals(message, "Registration Successful!");

        System.out.println("Registration Test Passed");
    }

    @Test
    public void verifyPasswordMismatch() {

        driver.findElement(By.id("userId")).sendKeys("Tester123");
        driver.findElement(By.id("password")).sendKeys("hello123");
        driver.findElement(By.id("confirmPassword")).sendKeys("hello456");
        driver.findElement(By.id("name")).sendKeys("Tester One");
        driver.findElement(By.id("email")).sendKeys("tester@gmail.com");
        driver.findElement(By.id("captchaInput")).sendKeys("A7K4");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String message = driver.findElement(By.id("message")).getText();

        Assert.assertEquals(message, "Passwords do not match!");

        System.out.println("Password Mismatch Test Passed");
    }


    
@Test
public void verifyEmptyFormSubmission() {

    boolean isValid = (Boolean) ((JavascriptExecutor) driver)
        .executeScript("return document.getElementById('registrationForm').checkValidity();");

    Assert.assertFalse(isValid, "Empty form should not be valid");

    System.out.println("Empty Form Validation Test Passed");
}

@Test
public void verifyInvalidEmail() {

    driver.findElement(By.id("userId")).sendKeys("Tester123");
    driver.findElement(By.id("password")).sendKeys("hello123");
    driver.findElement(By.id("confirmPassword")).sendKeys("hello123");
    driver.findElement(By.id("name")).sendKeys("Tester One");
    driver.findElement(By.id("email")).sendKeys("invalid-email");

    boolean isValid = (Boolean) ((JavascriptExecutor) driver)
        .executeScript("return document.getElementById('email').checkValidity();");

    Assert.assertFalse(isValid, "Invalid email should not be accepted");

    System.out.println("Invalid Email Test Passed");
}

@Test
public void verifyIncorrectCaptcha() {

    driver.findElement(By.id("userId")).sendKeys("Tester123");
    driver.findElement(By.id("password")).sendKeys("hello123");
    driver.findElement(By.id("confirmPassword")).sendKeys("hello123");
    driver.findElement(By.id("name")).sendKeys("Tester One");
    driver.findElement(By.id("email")).sendKeys("tester@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("WRONG");

    driver.findElement(By.cssSelector("button[type='submit']")).click();

    String message = driver.findElement(By.id("message")).getText();

    Assert.assertEquals(message, "Incorrect verification code!");

    System.out.println("Incorrect CAPTCHA Test Passed");
}

@Test
public void verifyResetButton() {

    driver.findElement(By.id("userId")).sendKeys("Tester123");
    driver.findElement(By.id("name")).sendKeys("Tester One");

    driver.findElement(By.cssSelector("button[type='reset']")).click();

    String userId = driver.findElement(By.id("userId")).getAttribute("value");
    String name = driver.findElement(By.id("name")).getAttribute("value");

    Assert.assertEquals(userId, "");
    Assert.assertEquals(name, "");

    System.out.println("Reset Button Test Passed");
}

@Test
public void verifyDefaultCountry() {

    String country = driver.findElement(By.id("country"))
        .getAttribute("value");

    Assert.assertEquals(country, "India");

    System.out.println("Default Country Test Passed");
}



@Test
public void verifyPasswordMinimumLength() {

    driver.findElement(By.id("userId")).sendKeys("Tester123");
    driver.findElement(By.id("password")).sendKeys("abc");
    driver.findElement(By.id("confirmPassword")).sendKeys("abc");
    driver.findElement(By.id("name")).sendKeys("Tester One");
    driver.findElement(By.id("email")).sendKeys("tester@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("A7K4");

    boolean isValid = (Boolean) ((JavascriptExecutor) driver)
        .executeScript("return document.getElementById('password').checkValidity();");

    Assert.assertFalse(isValid, "Password shorter than 6 characters should be invalid");

    System.out.println("Password Minimum Length Test Passed");
}


@Test
public void verifyCaptchaRefresh() {

    String originalCaptcha = driver.findElement(By.id("captchaCode")).getText();

    driver.findElement(By.id("refreshCaptcha")).click();

    String refreshedCaptcha = driver.findElement(By.id("captchaCode")).getText();

    Assert.assertNotEquals(refreshedCaptcha, originalCaptcha,
        "CAPTCHA should change after clicking refresh");

    Assert.assertEquals(refreshedCaptcha.length(), 4,
        "CAPTCHA should contain exactly 4 characters");

    System.out.println("CAPTCHA Refresh Test Passed");
}


@Test
public void verifyResetAfterValidationError() {

    driver.findElement(By.id("userId")).sendKeys("Tester123");
    driver.findElement(By.id("password")).sendKeys("hello123");
    driver.findElement(By.id("confirmPassword")).sendKeys("wrong123");
    driver.findElement(By.id("name")).sendKeys("Tester One");
    driver.findElement(By.id("email")).sendKeys("tester@gmail.com");
    driver.findElement(By.id("captchaInput")).sendKeys("A7K4");

    driver.findElement(By.cssSelector("button[type='submit']")).click();

    String errorMessage = driver.findElement(By.id("message")).getText();

    Assert.assertEquals(errorMessage, "Passwords do not match!");

    driver.findElement(By.cssSelector("button[type='reset']")).click();

    String clearedMessage = driver.findElement(By.id("message")).getText();
    String userId = driver.findElement(By.id("userId")).getAttribute("value");

    Assert.assertEquals(clearedMessage, "");
    Assert.assertEquals(userId, "");

    System.out.println("Reset After Validation Error Test Passed");
}


@Test
public void verifyMobileResponsiveness() {

    driver.manage().window().setSize(new Dimension(375, 812));

    JavascriptExecutor js = (JavascriptExecutor) driver;

    long pageWidth = (Long) js.executeScript(
        "return document.documentElement.scrollWidth;"
    );

    long screenWidth = (Long) js.executeScript(
        "return document.documentElement.clientWidth;"
    );

    Assert.assertTrue(pageWidth <= screenWidth,
        "Mobile page should not have horizontal overflow");

    Assert.assertTrue(driver.findElement(By.id("registrationForm")).isDisplayed());

    System.out.println("Mobile Responsiveness Test Passed");
}

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
