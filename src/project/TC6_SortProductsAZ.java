
package project;

import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC6_SortProductsAZ extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 6)
    public void test() {

        start_report("Verify products sorting from A-Z");

        loginToSauceDemo();

        Select sort = new Select(driver.findElement(repo.sortDropdown));

        sort.selectByValue("az");

        ArrayList<String> actual = new ArrayList<>();

        ArrayList<String> expected = new ArrayList<>();

        for (int i = 0; i < driver.findElements(repo.productNames).size(); i++) {

            actual.add(driver.findElements(repo.productNames).get(i).getText());
        }

        expected.addAll(actual);

        Collections.sort(expected);

        if (actual.equals(expected)) {

            markStatus("pass", "Products are sorted alphabetically from A-Z.");

        } else {

            markStatus("fail", "Products are not sorted from A-Z.");
        }

    }

}
