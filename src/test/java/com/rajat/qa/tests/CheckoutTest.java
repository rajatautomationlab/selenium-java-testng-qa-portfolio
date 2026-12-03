package com.rajat.qa.tests;

import com.rajat.qa.base.AuthenticatedTest;
import com.rajat.qa.pages.CartPage;
import com.rajat.qa.pages.CheckoutPage;
import com.rajat.qa.pages.InventoryPage;
import com.rajat.qa.pages.Product;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.testng.Assert.assertEquals;

public class CheckoutTest extends AuthenticatedTest {

    private static final String FIRST_NAME = "Alex";
    private static final String LAST_NAME = "Taylor";
    private static final String POSTAL_CODE = "10001";

    @DataProvider(name = "missingCheckoutFields")
    public Object[][] missingCheckoutFields() {
        return new Object[][] {
                {"", LAST_NAME, POSTAL_CODE, "First Name"},
                {FIRST_NAME, "", POSTAL_CODE, "Last Name"},
                {FIRST_NAME, LAST_NAME, "", "Postal Code"}
        };
    }

    @Test(groups = "regression", dataProvider = "missingCheckoutFields",
            description = "TC_UI_006 - Validate mandatory checkout information")
    public void requiresCheckoutField(String firstName, String lastName, String postalCode, String field) {
        CheckoutPage checkout = cartWithBackpack().startCheckout();
        checkout.submitCustomerInformation(firstName, lastName, postalCode);

        assertEquals(checkout.getErrorMessage(), "Error: " + field + " is required");
    }

    @Test(groups = "regression", description = "TC_UI_007 - Verify checkout order summary and price calculation")
    public void carriesCartContentsAndCalculatesTotal() {
        CartPage cart = cartWithBackpack();
        List<Product> cartProducts = cart.getProducts();
        assertEquals(cartProducts, List.of(new Product("Sauce Labs Backpack", new BigDecimal("29.99"))),
                "Cart setup contents");

        CheckoutPage checkout = cart.startCheckout();
        checkout.submitCustomerInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);

        assertEquals(checkout.getProducts(), cartProducts, "Products and prices carried into checkout");
        BigDecimal expectedSubtotal = cartProducts.stream().map(Product::price).reduce(BigDecimal.ZERO, BigDecimal::add);
        assertMoneyEquals(checkout.getSubtotal(), expectedSubtotal, "Item subtotal");
        assertMoneyEquals(checkout.getTotal(), expectedSubtotal.add(checkout.getTax()), "Total including displayed tax");
    }

    @Test(groups = {"smoke", "regression"}, description = "TC_UI_008 - Complete order successfully")
    public void completesOrder() {
        CheckoutPage checkout = cartWithBackpack().startCheckout();
        checkout.submitCustomerInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkout.finishOrder();

        assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!");
        checkout.returnToInventory();
        assertEquals(inventory().getTitle(), "Products");
    }

    private CartPage cartWithBackpack() {
        InventoryPage inventory = inventory();
        inventory.addBackpackToCart();
        return inventory.openCart();
    }

    private static void assertMoneyEquals(BigDecimal actual, BigDecimal expected, String label) {
        assertEquals(actual.stripTrailingZeros(), expected.stripTrailingZeros(), label);
    }
}
