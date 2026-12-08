package test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import page.CartPage;
import page.ProductPage;

public class CartTest extends BaseTest {

    @Test
    
    public void addTwoProductsToCart() {
        loginAsStandardUser();
        ProductPage products = new ProductPage(driver);

        products.openBackpack();
        products.addToCartFromDetails();
        products.backToProducts();
        waitSeconds(2);

        products.addBikeLightToCart();

        products.openCart();

        CartPage cart = new CartPage(driver);
        List<String> items = cart.getItemNames();

        Assert.assertEquals(items.size(), 2);
        Assert.assertTrue(items.contains("Sauce Labs Backpack"));
        Assert.assertTrue(items.contains("Sauce Labs Bike Light"));
    }


}