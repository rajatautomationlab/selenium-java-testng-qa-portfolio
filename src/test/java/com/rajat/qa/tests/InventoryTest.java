package com.rajat.qa.tests;

import com.rajat.qa.base.AuthenticatedTest;
import com.rajat.qa.pages.InventoryPage;
import com.rajat.qa.pages.Product;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.testng.Assert.assertEquals;

public class InventoryTest extends AuthenticatedTest {

    private static final Product BACKPACK = new Product("Sauce Labs Backpack", new BigDecimal("29.99"));

    @Test(groups = "regression", description = "TC_UI_003 - Verify product catalogue")
    public void displaysProductCatalogue() {
        assertEquals(inventory().getTitle(), "Products");
        assertEquals(inventory().getProducts().size(), 6, "Catalogue product count");
    }

    @Test(groups = "regression", description = "TC_UI_004 - Verify product sorting by price low to high")
    public void sortsProductsByAscendingPrice() {
        InventoryPage inventory = inventory();
        List<Product> original = inventory.getProducts();
        List<BigDecimal> expectedPrices = original.stream().map(Product::price).sorted().toList();

        inventory.sortByPriceLowToHigh();

        List<Product> sorted = inventory.getProducts();
        assertEquals(sorted.stream().map(Product::price).toList(), expectedPrices, "Full catalogue price order");
        Comparator<Product> byName = Comparator.comparing(Product::name);
        assertEquals(sorted.stream().sorted(byName).toList(), original.stream().sorted(byName).toList(),
                "Sorting preserves products and their prices");
    }

    @Test(groups = {"smoke", "regression"}, description = "TC_UI_005 - Add product to shopping cart")
    public void addsBackpackToCart() {
        InventoryPage inventory = inventory();
        inventory.addBackpackToCart();

        assertEquals(inventory.getCartCount(), "1");
        assertEquals(inventory.openCart().getProducts(), List.of(BACKPACK), "Cart contents");
    }
}
