package tests;

import base.BaseTest;
import pages.ProductsPage;

import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

@Test
public void addProduct() throws InterruptedException{

ProductsPage product = new ProductsPage(driver);

product.clickProducts();
product.addProduct();

}

}