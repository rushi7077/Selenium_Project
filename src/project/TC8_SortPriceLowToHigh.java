
package project;

import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC8_SortPriceLowToHigh extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 8)
    public void test() {

        start_report("Verify price sorting from low to high");

        loginToSauceDemo();

        Select sort = new Select(driver.findElement(repo.sortDropdown));

        sort.selectByValue("lohi");

        ArrayList<Double> actual = new ArrayList<>();

        ArrayList<Double> expected = new ArrayList<>();

        for (int i = 0; i < driver.findElements(repo.productPrices).size(); i++) {

            String price = driver.findElements(repo.productPrices)
                    .get(i).getText().replace("$", "");

            actual.add(Double.parseDouble(price));
        }

        expected.addAll(actual);

        Collections.sort(expected);

        if (actual.equals(expected)) {

            markStatus("pass", "Products are sorted from lowest to highest price.");

        } else {

            markStatus("fail", "Price sorting from low to high is incorrect.");
        }

    }

}
