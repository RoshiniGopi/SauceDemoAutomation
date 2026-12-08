package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import page.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test(priority = 2)
    public void invalidLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("wrong_user", "secret_sauce");

        Assert.assertTrue(login.getErrorMessage().contains("do not match"));
    }

    @Test(priority = 3)
    public void emptyUsername() {
        LoginPage login = new LoginPage(driver);
        login.login("", "secret_sauce");

        Assert.assertTrue(login.getErrorMessage().contains("Username is required"));
    }
}
