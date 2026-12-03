package com.rajat.qa.pages;

import java.math.BigDecimal;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public record Product(String name, BigDecimal price) {

    private static final By ITEM = By.cssSelector("[data-test='inventory-item']");
    private static final By NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By PRICE = By.cssSelector("[data-test='inventory-item-price']");

    static List<Product> readFrom(WebDriver driver) {
        return driver.findElements(ITEM).stream()
                .map(item -> new Product(item.findElement(NAME).getText(),
                        parsePrice(item.findElement(PRICE).getText())))
                .toList();
    }

    static BigDecimal parsePrice(String text) {
        int currencyPosition = text.indexOf('$');
        if (currencyPosition < 0) {
            throw new IllegalArgumentException("Expected a dollar amount in: " + text);
        }
        return new BigDecimal(text.substring(currencyPosition + 1).trim());
    }
}
