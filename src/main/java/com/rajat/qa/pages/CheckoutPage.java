package com.rajat.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;
import java.util.List;

public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = By.cssSelector("[data-test='firstName']");
    private static final By LAST_NAME = By.cssSelector("[data-test='lastName']");
    private static final By POSTAL_CODE = By.cssSelector("[data-test='postalCode']");
    private static final By CONTINUE = By.cssSelector("[data-test='continue']");
    private static final By ERROR = By.cssSelector("[data-test='error']");
    private static final By SUBTOTAL = By.cssSelector("[data-test='subtotal-label']");
    private static final By TAX = By.cssSelector("[data-test='tax-label']");
    private static final By TOTAL = By.cssSelector("[data-test='total-label']");
    private static final By FINISH = By.cssSelector("[data-test='finish']");
    private static final By CONFIRMATION = By.cssSelector("[data-test='complete-header']");
    private static final By BACK_HOME = By.cssSelector("[data-test='back-to-products']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void submitCustomerInformation(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE);
    }

    public String getErrorMessage() {
        return getText(ERROR);
    }

    public List<Product> getProducts() {
        waitVisible(SUBTOTAL);
        return Product.readFrom(driver);
    }

    public BigDecimal getSubtotal() {
        return Product.parsePrice(getText(SUBTOTAL));
    }

    public BigDecimal getTax() {
        return Product.parsePrice(getText(TAX));
    }

    public BigDecimal getTotal() {
        return Product.parsePrice(getText(TOTAL));
    }

    public void finishOrder() {
        click(FINISH);
    }

    public String getConfirmationMessage() {
        return getText(CONFIRMATION);
    }

    public void returnToInventory() {
        click(BACK_HOME);
    }
}
