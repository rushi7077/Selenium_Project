
package project;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC17_EndToEndPurchase extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 17)
    public void test() {

        start_report("Verify complete end-to-end purchase flow");


        loginToSauceDemo();
        pause(1000);

        markStatus("info", "User logged in successfully.");


        Select sort = new Select(driver.findElement(repo.sortDropdown));
        pause(1000);

        sort.selectByValue("az");
        pause(1000);

        markStatus("info", "Products sorted from A-Z.");


        doClick(repo.addBackpack);
        pause(1000);

        markStatus("info", "Product added to cart.");

        pause(1000);
        doClick(repo.cartIcon);

        markStatus("info", "Shopping cart opened.");
        pause(1000);
        doClick(repo.checkoutBtn);

        pause(1000);
        sendData(repo.firstName, "Rushikesh");

        sendData(repo.lastName, "Baravkar");

        sendData(repo.postalCode, "411001");
        pause(1000);

        doClick(repo.continueBtn);

        markStatus("info", "Customer details entered successfully.");

        pause(1000);
        doClick(repo.finishBtn);


        String actualMsg = fetchText(repo.orderConfirmation);

        String expectedMsg = "Thank you for your order!";

        if (actualMsg.equals(expectedMsg)) {

            markStatus("pass", "Purchase completed successfully.");

        } else {

            markStatus("fail", "Purchase was not completed successfully.");

            return;
        }


        doClick(repo.mnubtn);

        doClick(repo.logoutbtn);

        if (driver.findElement(repo.emailobj).isDisplayed()) {

            markStatus("pass", "User logged out successfully.");

        } else {

            markStatus("fail", "Logout functionality failed.");
        }

    }

}
