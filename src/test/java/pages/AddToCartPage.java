package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCartPage {

WebDriver driver;
WebDriverWait wait;

By addToCart = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
By viewCart = By.xpath("//u[contains(text(),'View Cart')]");

public AddToCartPage(WebDriver driver){

this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(15));

}

public void addProduct(){

WebElement product = wait.until(
ExpectedConditions.visibilityOfElementLocated(addToCart));

JavascriptExecutor js = (JavascriptExecutor) driver;

js.executeScript("arguments[0].scrollIntoView(true);", product);

js.executeScript("arguments[0].click();", product);

/* popup wait */
wait.until(ExpectedConditions.visibilityOfElementLocated(viewCart));

}

public void clickViewCart(){

wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();

}

}