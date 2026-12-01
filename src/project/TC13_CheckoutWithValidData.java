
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

        pause(1000);
        doClick(repo.addBackpack);

        pause(1000);
        doClick(repo.cartIcon);

        pause(1000);
        doClick(repo.checkoutBtn);

   
        sendData(repo.firstName, fname);

        sendData(repo.lastName, lname);

        sendData(repo.postalCode, zipcode);

        pause(1000);
        doClick(repo.continueBtn);

        pause(1000);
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
