package com.rajat.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BasePage {

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By SORT = By.cssSelector("[data-test='product-sort-container']");
    private static final By ADD_BACKPACK = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        return getText(TITLE);
    }

    public List<Product> getProducts() {
        waitVisible(SORT);
        return Product.readFrom(driver);
    }

    public void sortByPriceLowToHigh() {
        new Select(waitVisible(SORT)).selectByValue("lohi");
    }

    public void addBackpackToCart() {
        click(ADD_BACKPACK);
    }

    public String getCartCount() {
        return getText(CART_BADGE);
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }
}
