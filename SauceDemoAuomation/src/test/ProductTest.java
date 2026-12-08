package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import page.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void openProductDetails() {
        loginAsStandardUser();
        waitSeconds(2);

        ProductPage products = new ProductPage(driver);

        products.openBackpack();
        waitSeconds(2);


        Assert.assertEquals(products.getDetailsName(), "Sauce Labs Backpack");
    }

    @Test
    public void sortByPriceHighToLow() {
        loginAsStandardUser();
        waitSeconds(2);

        ProductPage products = new ProductPage(driver);

        products.sortHighToLow();
        waitSeconds(2);


        Assert.assertEquals(products.getFirstProductName(), "Sauce Labs Fleece Jacket");
    }

    @Test
    public void scrollDownAndUp() {
        loginAsStandardUser();
        ProductPage products = new ProductPage(driver);

        products.scrollDown();
        waitSeconds(2);

        products.scrollUp();
        waitSeconds(2);


        Assert.assertEquals(products.getTitle(), "Products");
    }

}
