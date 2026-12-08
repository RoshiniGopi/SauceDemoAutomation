package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }


    public String getTitle() {
        return driver.findElement(By.className("title")).getText();
    }

    public void openBackpack() {
        driver.findElement(By.xpath("//img[@alt='Sauce Labs Backpack']")).click();
    }

    public void addBackpackToCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    }

    public void addBikeLightToCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
    }

    public void sortHighToLow() {
        Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));
        dropdown.selectByVisibleText("Price (high to low)");
    }

    public String getFirstProductName() {
        return driver.findElement(By.className("inventory_item_name")).getText();
    }

    public void scrollDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1000)");
    }

    public void scrollUp() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-1000)");
    }

    public void openCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }


    public String getDetailsName() {
        return driver.findElement(By.className("inventory_details_name")).getText();
    }

    public void addToCartFromDetails() {
        driver.findElement(By.id("add-to-cart")).click();
    }

    public void backToProducts() {
        driver.findElement(By.id("back-to-products")).click();
    }

}
