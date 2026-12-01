
package project;

import org.testng.annotations.Test;

public class TC13_CheckoutWithValidData extends Utility {

    SwagRepository repo = new SwagRepository();

    String fname = "Rushikesh";

    String lname = "Baravkar";

    String zipcode = "411001";

    @Test(priority = 13)
    public void test() {

        start_report("Verify checkout with valid customer details");

        loginToSauceDemo();

        // Add product to cart
        doClick(repo.addBackpack);

        // Open cart
        doClick(repo.cartIcon);

        // Checkout
        doClick(repo.checkoutBtn);

        // Enter customer details
        sendData(repo.firstName, fname);

        sendData(repo.lastName, lname);

        sendData(repo.postalCode, zipcode);

        // Continue checkout
        doClick(repo.continueBtn);

        // Finish order
        doClick(repo.finishBtn);

        String actualMsg = fetchText(repo.orderConfirmation);

        String expectedMsg = "Thank you for your order!";

        System.out.println("Actual Message: " + actualMsg);

        System.out.println("Expected Message: " + expectedMsg);

        if (actualMsg.equals(expectedMsg)) {

            markStatus("pass", "Order placed successfully.");

        } else {

            markStatus("fail", "Order confirmation message is incorrect.");
        }

    }

}
