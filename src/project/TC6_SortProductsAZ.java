package project;

import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC6_SortProductsAZ extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 6)
    public void test() {

        start_report("Verify sorting products A-Z");

        loginToSauceDemo();
        pause(1000);

        Select sort = new Select(driver.findElement(repo.sortDropdown));
        pause(1000);

        sort.selectByVisibleText("Name (A to Z)");
        pause(1000);

        ArrayList<String> actual = new ArrayList<>();

        ArrayList<String> expected = new ArrayList<>();

        for(int i = 0; i < driver.findElements(repo.productNames).size(); i++) {

            actual.add(driver.findElements(repo.productNames).get(i).getText());
            pause(1000);
        }

        expected.addAll(actual);

        Collections.sort(expected);

        if(actual.equals(expected)) {

            markStatus("pass", "Products sorted successfully A-Z.");

        } else {

            markStatus("fail", "Products sorting A-Z failed.");
        }

    }
}