package com.rajat.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CartPage extends BasePage {

    private static final By CHECKOUT = By.cssSelector("[data-test='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<Product> getProducts() {
        waitVisible(CHECKOUT);
        return Product.readFrom(driver);
    }

    public CheckoutPage startCheckout() {
        click(CHECKOUT);
        return new CheckoutPage(driver);
    }
}
