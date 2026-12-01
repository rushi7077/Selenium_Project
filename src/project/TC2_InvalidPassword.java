
package project;

import org.testng.annotations.Test;

public class TC2_InvalidPassword extends Utility {

    SwagRepository repo = new SwagRepository();

    String username = "standard_user";
    String password = "wrong_password";

    String expectedMsg =
            "Epic sadface: Username and password do not match any user in this service";

    @Test(priority = 2)
    public void test() {

        start_report("Verifying error message for invalid password");

        sendData(repo.emailobj, username);
        sendData(repo.passobj, password);
        pause(1000);

        doClick(repo.btnobj);

        String actualMsg = fetchText(repo.errorCont);

        System.out.println("Actual Message: " + actualMsg);
        System.out.println("Expected Message: " + expectedMsg);

        if (actualMsg.equals(expectedMsg)) {
            markStatus("pass", "Error message is displayed correctly");
        } else {
            markStatus("fail", "Error message is incorrect");
        }

        driver.navigate().refresh();
    }
}
