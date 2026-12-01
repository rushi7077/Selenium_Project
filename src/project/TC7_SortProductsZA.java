
package project;

import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC7_SortProductsZA extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 7)
    public void test() {

        start_report("Verify products sorting from Z-A");

        // Login
        loginToSauceDemo();

        // Select sorting option Z-A
        Select sort = new Select(driver.findElement(repo.sortDropdown));

        sort.selectByVisibleText("Name (Z to A)");

        // Store actual product names
        ArrayList<String> actual = new ArrayList<String>();

        ArrayList<String> expected = new ArrayList<String>();

        for(int i = 0; i < driver.findElements(repo.productNames).size(); i++) {

            actual.add(driver.findElements(repo.productNames).get(i).getText());

        }

        // Create expected sorted list
        expected.addAll(actual);

        Collections.sort(expected, Collections.reverseOrder());

        // Verify sorting
        if(actual.equals(expected)) {

            markStatus("pass", "Products sorted successfully from Z-A.");

        }
        else {

            markStatus("fail", "Products are not sorted from Z-A.");

        }

    }

}
