package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

WebDriver driver;
WebDriverWait wait;

By products = By.xpath("//a[@href='/products']");
By addToCart = By.xpath("(//a[@data-product-id='1'])[1]");

public ProductsPage(WebDriver driver){

this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(10));

}

public void clickProducts() throws InterruptedException{

WebElement productBtn =
wait.until(ExpectedConditions.elementToBeClickable(products));

Thread.sleep(2000);

productBtn.click();

}

public void addProduct() throws InterruptedException{

JavascriptExecutor js = (JavascriptExecutor) driver;

// hide ads
js.executeScript(
"document.querySelectorAll('iframe').forEach(el => el.style.display='none');"
);

WebElement cartBtn =
wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart));

js.executeScript("arguments[0].scrollIntoView(true);", cartBtn);

Thread.sleep(2000);

js.executeScript("arguments[0].click();", cartBtn);

}

}