
package project;

import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC9_SortPriceHighToLow extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 9)
    public void test() {

        start_report("Verify price sorting from high to low");


        loginToSauceDemo();
        pause(1000);


        Select sort = new Select(driver.findElement(repo.sortDropdown));
        pause(1000);

        sort.selectByVisibleText("Price (high to low)");
        pause(1000);

        ArrayList<Double> actual = new ArrayList<Double>();

        ArrayList<Double> expected = new ArrayList<Double>();

        for(int i = 0; i < driver.findElements(repo.productPrices).size(); i++) {

            String price = driver.findElements(repo.productPrices)
                    .get(i).getText().replace("$", "");

            actual.add(Double.parseDouble(price));

        }


        expected.addAll(actual);

        Collections.sort(expected, Collections.reverseOrder());


        if(actual.equals(expected)) {

            markStatus("pass", "Products sorted successfully from high to low price.");

        }
        else {

            markStatus("fail", "Products are not sorted from high to low price.");

        }

    }

}
