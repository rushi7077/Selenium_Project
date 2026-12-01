
package project;

import org.testng.annotations.Test;

public class TC5_ProductList extends Utility {

    SwagRepository repo = new SwagRepository();

    @Test(priority = 5)
    public void test() {

        start_report("Verify all products are displayed");

        loginToSauceDemo();
        pause(1000);

        int totalProducts = driver.findElements(repo.productList).size();

        int totalNames = driver.findElements(repo.productNames).size();

        int totalPrices = driver.findElements(repo.productPrices).size();

        int totalImages = driver.findElements(repo.productImages).size();

        if (totalProducts > 0 &&
            totalProducts == totalNames &&
            totalProducts == totalPrices &&
            totalProducts == totalImages) {

            markStatus("pass", "All products, names, prices and images are displayed.");

        } else {

            markStatus("fail", "Product details are missing.");
        }

        for (int i = 0; i < totalProducts; i++) {

            boolean nameVisible = driver.findElements(repo.productNames)
                    .get(i).isDisplayed();

            boolean priceVisible = driver.findElements(repo.productPrices)
                    .get(i).isDisplayed();

            boolean imageVisible = driver.findElements(repo.productImages)
                    .get(i).isDisplayed();

            if (nameVisible && priceVisible && imageVisible) {

                markStatus("pass", "Product " + (i + 1) + " details are visible.");

            } else {

                markStatus("fail", "Product " + (i + 1) + " details are missing.");
            }
            pause(1000);
        }

    }

}
