
package project;

import org.testng.annotations.Test;

public class TC3_EmptyLoginField extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 3)
    public void test() {

        start_report("Verifying error messages for empty login fields");

        // 1. Both fields empty

        doClick(repo.btnobj);

        if (driver.findElement(repo.errorCont).isDisplayed()) {

            markStatus("pass", "Error displayed for both empty fields");

        } else {

            markStatus("fail", "Error not displayed for both empty fields");
        }

        driver.navigate().refresh();

        // 2. Username empty

        sendData(repo.passobj, "secret_sauce");

        doClick(repo.btnobj);

        if (driver.findElement(repo.errorCont).isDisplayed()) {

            markStatus("pass", "Error displayed for empty username");

        } else {

            markStatus("fail", "Error not displayed for empty username");
        }

        driver.navigate().refresh();

        // 3. Password empty

        sendData(repo.emailobj, "standard_user");

        doClick(repo.btnobj);

        if (driver.findElement(repo.errorCont).isDisplayed()) {

            markStatus("pass", "Error displayed for empty password");

        } else {

            markStatus("fail", "Error not displayed for empty password");
        }

        driver.navigate().refresh();
    }
}
