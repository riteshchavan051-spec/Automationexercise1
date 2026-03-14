package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

@Test
public void checkoutProduct() throws InterruptedException {

AddToCartPage cart = new AddToCartPage(driver);
CheckoutPage checkout = new CheckoutPage(driver);

/* Add product */
cart.addProduct();

Thread.sleep(2000);

/* View cart */
cart.clickViewCart();

Thread.sleep(2000);

/* Checkout */
checkout.clickCheckout();

}

}