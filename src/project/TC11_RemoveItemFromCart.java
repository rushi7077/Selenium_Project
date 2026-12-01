
package project;

import org.testng.annotations.Test;

public class TC11_RemoveItemFromCart extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 11)
    public void test() {

        start_report("Verify removing item from cart");

        loginToSauceDemo();
        
        pause(1000);

        doClick(repo.addBackpack);
        pause(1000);

        doClick(repo.cartIcon);
        pause(1000);

        doClick(repo.removeBackpack);
        pause(1000);

        int actualCount = driver.findElements(repo.cartItems).size();

        if (actualCount == 0) {

            markStatus("pass", "Product removed successfully from cart.");

        } else {

            markStatus("fail", "Product is still available in cart.");
        }

    }

}
