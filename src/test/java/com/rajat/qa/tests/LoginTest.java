package com.rajat.qa.tests;

import com.rajat.qa.base.BaseTest;
import com.rajat.qa.pages.InventoryPage;
import com.rajat.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC_UI_001 - Login with valid credentials")
    public void loginWithValidCredentials() {
        new LoginPage(driver()).open().login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver());

        Assert.assertEquals(inventoryPage.getTitle(), "Products");
        Assert.assertTrue(driver().getCurrentUrl().contains("inventory.html"));
    }

    @Test(groups = {"regression"}, description = "TC_UI_002 - Login with invalid credentials")
    public void loginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }

    @Test(groups = {"regression"}, description = "TC_UI_009 - Login with locked out user")
    public void loginWithLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().contains("this user has been locked out"));
    }

    @DataProvider(name = "missingLoginFields")
    public Object[][] missingLoginFields() {
        return new Object[][] {
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"},
                {"", "", "Epic sadface: Username is required"}
        };
    }

    @Test(groups = "regression",
            dataProvider = "missingLoginFields",
            description = "TC_UI_010 - Validate mandatory login fields")
    public void validatesMandatoryLoginFields(
            String username, String password, String expectedError) {

        LoginPage loginPage = new LoginPage(driver()).open();

        loginPage.login(username, password);

        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Mandatory login field validation");
    }
}
