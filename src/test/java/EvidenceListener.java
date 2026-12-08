import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EvidenceListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        captureScreenshot(result, "Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        captureScreenshot(result, "Failed");
    }

    private void captureScreenshot(ITestResult result, String status) {
        try {
            Object instance = result.getInstance();

            WebDriver driver = ((RegistrationTest) instance).driver;

            if (driver == null) {
                return;
            }

            Path folder = Paths.get("target", "evidence", status);
            Files.createDirectories(folder);

            String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS")
            );

            String testName = result.getMethod()
                .getMethodName()
                .replaceAll("[^a-zA-Z0-9_-]", "_");

            File screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

            Path destination = folder.resolve(
                testName + "_" + timestamp + ".png"
            );

            Files.copy(
                screenshot.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: " + destination);

        } catch (IOException | RuntimeException e) {
            System.out.println(
                "Screenshot capture failed: " + e.getMessage()
            );
        }
    }
}
