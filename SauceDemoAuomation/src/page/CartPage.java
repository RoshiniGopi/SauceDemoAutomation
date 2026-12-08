package page;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	WebDriver driver;

    By itemName = By.className("inventory_item_name");
    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getItemNames() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemName));

        List<WebElement> items = driver.findElements(itemName);
        List<String> names = new ArrayList<>();

        for (WebElement item : items) {
            names.add(item.getText());
        }
        return names;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
	

}
