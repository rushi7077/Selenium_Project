
package project;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC17_EndToEndPurchase extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 17)
    public void test() {

        start_report("Verify complete end-to-end purchase flow");

        // STEP 1: Login
        loginToSauceDemo();

        markStatus("info", "User logged in successfully.");

        // STEP 2: Sort products
        Select sort = new Select(driver.findElement(repo.sortDropdown));

        sort.selectByValue("az");

        markStatus("info", "Products sorted from A-Z.");

        // STEP 3: Add product to cart
        doClick(repo.addBackpack);

        markStatus("info", "Product added to cart.");

        // STEP 4: Open cart
        doClick(repo.cartIcon);

        markStatus("info", "Shopping cart opened.");

        // STEP 5: Checkout
        doClick(repo.checkoutBtn);

        // STEP 6: Enter customer details
        sendData(repo.firstName, "Rushikesh");

        sendData(repo.lastName, "Baravkar");

        sendData(repo.postalCode, "411001");

        doClick(repo.continueBtn);

        markStatus("info", "Customer details entered successfully.");

        // STEP 7: Finish purchase
        doClick(repo.finishBtn);

        // STEP 8: Verify order confirmation
        String actualMsg = fetchText(repo.orderConfirmation);

        String expectedMsg = "Thank you for your order!";

        if (actualMsg.equals(expectedMsg)) {

            markStatus("pass", "Purchase completed successfully.");

        } else {

            markStatus("fail", "Purchase was not completed successfully.");

            return;
        }

        // STEP 9: Logout
        doClick(repo.mnubtn);

        doClick(repo.logoutbtn);

        if (driver.findElement(repo.emailobj).isDisplayed()) {

            markStatus("pass", "User logged out successfully.");

        } else {

            markStatus("fail", "Logout functionality failed.");
        }

    }

}
