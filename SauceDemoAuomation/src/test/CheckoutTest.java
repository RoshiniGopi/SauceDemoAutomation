package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import page.CartPage;
import page.CheckoutPage;
import page.ProductPage;

public class CheckoutTest extends BaseTest{
	@Test
	
	 public void completeOrder() {
	        loginAsStandardUser();

	        ProductPage products = new ProductPage(driver);
	        products.addBackpackToCart();
	        waitSeconds(2);

	        products.openCart();

	        CartPage cart = new CartPage(driver);
	        cart.clickCheckout();

	        CheckoutPage checkout = new CheckoutPage(driver);
	        checkout.fillDetails("Alexa", "Marie", "600067");
	        waitSeconds(2);

	        checkout.clickContinue();
	        waitSeconds(2);

	        checkout.clickFinish();
	        waitSeconds(2);


	        Assert.assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!");
	    }

}
