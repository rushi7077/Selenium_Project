
package project;

import org.testng.annotations.Test;

public class TC4_LockedUserLogin extends Utility {

    SwagRepository repo = new SwagRepository();

    String username = "locked_out_user";
    String password = "secret_sauce";

    String expectedMsg =
            "Epic sadface: Sorry, this user has been locked out.";

    @Test(priority = 4)
    public void test() {

        start_report("Verifying error message for locked out user");

        sendData(repo.emailobj, username);
        sendData(repo.passobj, password);
        pause(1000);
        doClick(repo.btnobj);

        String actualMsg = fetchText(repo.errorCont);

        System.out.println("Actual Message: " + actualMsg);
        System.out.println("Expected Message: " + expectedMsg);

        if (actualMsg.equals(expectedMsg)) {
            markStatus("pass", "Error message is correct");
        } else {
            markStatus("fail", "Error message is incorrect");
        }

        driver.navigate().refresh();
    }
}
