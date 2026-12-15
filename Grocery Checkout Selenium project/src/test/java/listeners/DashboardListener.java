package listeners;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class DashboardListener implements ITestListener {

    private static final String[][] TEST_CASES = {
        {"TC001", "Verify product display", "verifyProductDisplay"},
        {"TC002", "Add product to cart", "verifyAddProductToCart"},
        {"TC003", "Duplicate product addition", "verifyDuplicateProductAddition"},
        {"TC004", "Verify cart quantity", "verifyCartAndTotal"},
        {"TC005", "Update product quantity", "verifyQuantityUpdate"},
        {"TC006", "Remove product from cart", "verifyRemoveProduct"},
        {"TC007", "Verify cart total", "verifyCartTotal"},
        {"TC008", "Empty cart checkout", "verifyEmptyCartCheckout"},
        {"TC009", "Successful checkout", "verifySuccessfulCheckout"},
        {"TC010", "Mandatory customer name", "verifyMandatoryNameValidation"},
        {"TC011", "Mandatory phone number", "verifyMandatoryPhoneValidation"},
        {"TC012", "Mandatory delivery address", "verifyMandatoryAddressValidation"},
        {"TC013", "Payment method selection", "verifyPaymentMethodSelection"},
        {"TC014", "Invalid phone number", "verifyInvalidPhoneValidation"},
        {"TC015", "Multiple product checkout", "verifyMultipleProductCheckout"},
        {"TC016", "Order confirmation details", "verifyOrderConfirmationDetails"},
        {"TC017", "Cart reset after order", "verifyCartResetAfterOrder"}
    };

    private final Map<String, String> statuses = new LinkedHashMap<>();

    public DashboardListener() {
        for (String[] test : TEST_CASES) {
            statuses.put(test[2], "Not Attempted");
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        updateStatus(result, "Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        updateStatus(result, "Failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        updateStatus(result, "Not Attempted");
    }

    private void updateStatus(ITestResult result, String status) {
        String methodName = result.getMethod().getMethodName();

        if (statuses.containsKey(methodName)) {
            statuses.put(methodName, status);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        StringBuilder json = new StringBuilder();
        json.append("{\"tests\":[");

        for (int i = 0; i < TEST_CASES.length; i++) {
            String[] test = TEST_CASES[i];

            if (i > 0) {
                json.append(",");
            }

            json.append("{")
                .append("\"id\":\"").append(test[0]).append("\",")
                .append("\"name\":\"").append(test[1]).append("\",")
                .append("\"status\":\"").append(statuses.get(test[2])).append("\"")
                .append("}");
        }

        json.append("]}");

        try {
            Path output = Path.of("grocery-app", "test-results.json");
            Files.createDirectories(output.getParent());
            Files.writeString(output, json.toString(), StandardCharsets.UTF_8);
            System.out.println("Dashboard results generated: " + output);
        } catch (Exception e) {
            System.err.println("Could not generate dashboard results.");
            e.printStackTrace();
        }
    }
}
