package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

WebDriver driver;

By signupLogin = By.linkText("Signup / Login");
By products = By.linkText("Products");
By cart = By.linkText("Cart");

public HomePage(WebDriver driver)
{
this.driver = driver;
}

public void clickSignupLogin()
{
driver.findElement(signupLogin).click();
}

public void clickProducts()
{
driver.findElement(products).click();
}

public void clickCart()
{
driver.findElement(cart).click();
}

}