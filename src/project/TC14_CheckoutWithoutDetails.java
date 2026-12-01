
package project;

import org.testng.annotations.Test;

public class TC14_CheckoutWithoutDetails extends Utility {

    SwagRepository repo = new SwagRepository();

    String expectedMsg = "Error: First Name is required";

    @Test(priority = 14)
    public void test() {

        start_report("Verify checkout validation without customer details");

        loginToSauceDemo();

        // Add product
        doClick(repo.addBackpack);

        // Open cart
        doClick(repo.cartIcon);

        // Click checkout
        doClick(repo.checkoutBtn);

        // Click continue without entering details
        doClick(repo.continueBtn);

        String actualMsg = fetchText(repo.checkoutError);

        System.out.println("Actual Message: " + actualMsg);

        System.out.println("Expected Message: " + expectedMsg);

        if (actualMsg.equals(expectedMsg)) {

            markStatus("pass", "Validation error displayed correctly.");

        } else {

            markStatus("fail", "Checkout validation error is incorrect.");
        }

    }

}
