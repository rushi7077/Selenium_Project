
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

        loginToSauceDemo();

        Select sort = new Select(driver.findElement(repo.sortDropdown));

        sort.selectByValue("za");

        ArrayList<String> actual = new ArrayList<>();

        ArrayList<String> expected = new ArrayList<>();

        for (int i = 0; i < driver.findElements(repo.productNames).size(); i++) {

            actual.add(driver.findElements(repo.productNames).get(i).getText());
        }

        expected.addAll(actual);

        Collections.sort(expected, Collections.reverseOrder());

        if (actual.equals(expected)) {

            markStatus("pass", "Products are sorted alphabetically from Z-A.");

        } else {

            markStatus("fail", "Products are not sorted from Z-A.");
        }

    }

}
