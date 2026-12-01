
package project;

import org.testng.annotations.Test;

public class TC12_VerifyCartBadge extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 12)
    public void test() {

        start_report("Verify cart badge count");

        loginToSauceDemo();
        pause(1000);

        doClick(repo.addBackpack);
        pause(1000);

        doClick(repo.addBikeLight);
        pause(1000);

        doClick(repo.addBoltTShirt);
        pause(1000);

        String actualCount = fetchText(repo.cartBadge);

        if (actualCount.equals("3")) {

            markStatus("pass", "Cart badge displays correct count: 3.");

        } else {

            markStatus("fail", "Cart badge displays incorrect count: " + actualCount);
        }

    }

}
