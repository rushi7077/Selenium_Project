
package project;

import org.testng.annotations.Test;

public class TC16_ProductDetails extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 16)
    public void test() {

        start_report("Verify opening product details");

        loginToSauceDemo();

        // Get first product name
        String expectedName = driver.findElements(repo.productNames)
                .get(0).getText();

        // Click first product
        driver.findElements(repo.productNames).get(0).click();

        // Fetch product detail name
        String actualName = fetchText(repo.productDetailName);

        System.out.println("Expected Product: " + expectedName);

        System.out.println("Actual Product: " + actualName);

        if (actualName.equals(expectedName)) {

            markStatus("pass", "Product details page opened successfully.");

        } else {

            markStatus("fail", "Product details page did not open correctly.");
        }

    }

}
