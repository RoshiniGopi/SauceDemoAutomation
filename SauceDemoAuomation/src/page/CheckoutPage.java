package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	 WebDriver driver;

	    public CheckoutPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void fillDetails(String firstName, String lastName, String zip) {
	        driver.findElement(By.id("first-name")).sendKeys(firstName);
	        driver.findElement(By.id("last-name")).sendKeys(lastName);
	        driver.findElement(By.id("postal-code")).sendKeys(zip);
	    }

	    public void clickContinue() {
	        driver.findElement(By.id("continue")).click();
	    }

	    public void clickFinish() {
	        driver.findElement(By.id("finish")).click();
	    }

	    public String getConfirmationMessage() {
	        return driver.findElement(By.className("complete-header")).getText();
	    }

}
