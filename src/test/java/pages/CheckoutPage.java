package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

WebDriver driver;
WebDriverWait wait;

By checkout = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

public CheckoutPage(WebDriver driver){

this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(15));

}

public void clickCheckout(){

wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();

}

}