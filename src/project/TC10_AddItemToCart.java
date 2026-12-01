
package project;

import org.testng.annotations.Test;

public class TC10_AddItemToCart extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 10)
    public void test() {

        start_report("Verify adding item to cart");

        loginToSauceDemo();
        
        pause(1000);

        doClick(repo.addBackpack);
        pause(1000);

        String actualCount = fetchText(repo.cartBadge);

        if (actualCount.equals("1")) {

            markStatus("pass", "Product added successfully. Cart count is 1.");

        } else {

            markStatus("fail", "Product was not added successfully.");
        }

    }

}
