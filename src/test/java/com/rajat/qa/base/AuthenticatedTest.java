package com.rajat.qa.base;

import com.rajat.qa.pages.InventoryPage;
import com.rajat.qa.pages.LoginPage;
import org.testng.annotations.BeforeMethod;

public abstract class AuthenticatedTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void logIn() {
        new LoginPage(driver()).open().login("standard_user", "secret_sauce");
    }

    protected InventoryPage inventory() {
        return new InventoryPage(driver());
    }
}
