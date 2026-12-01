
package project;

import org.testng.annotations.Test;

public class TC15_Logout extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 15)
    public void test() {

        start_report("Verify logout functionality");

        loginToSauceDemo();
        pause(1000);


        doClick(repo.mnubtn);
        pause(1000);


        doClick(repo.logoutbtn);
        pause(1000);

        String actualUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + actualUrl);

        if (actualUrl.contains("saucedemo.com")) {

            boolean loginDisplayed = driver.findElement(repo.emailobj).isDisplayed();

            if (loginDisplayed) {

                markStatus("pass", "User logged out successfully and redirected to login page.");

            } else {

                markStatus("fail", "Login page is not displayed after logout.");
            }

        } else {

            markStatus("fail", "User is not redirected to login page.");
        }

    }

}
