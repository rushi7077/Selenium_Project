
package project;

import org.testng.annotations.Test;

public class TC12_VerifyCartBadge extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 12)
    public void test() {

        start_report("Verify cart badge count");

        loginToSauceDemo();

        doClick(repo.addBackpack);

        doClick(repo.addBikeLight);

        doClick(repo.addBoltTShirt);

        String actualCount = fetchText(repo.cartBadge);

        if (actualCount.equals("3")) {

            markStatus("pass", "Cart badge displays correct count: 3.");

        } else {

            markStatus("fail", "Cart badge displays incorrect count: " + actualCount);
        }

    }

}
