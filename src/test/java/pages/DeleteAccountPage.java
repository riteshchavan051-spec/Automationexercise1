package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteAccountPage {

WebDriver driver;
WebDriverWait wait;

By loginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
By email = By.xpath("//input[@data-qa='login-email']");
By password = By.xpath("//input[@data-qa='login-password']");
By loginBtn = By.xpath("//button[@data-qa='login-button']");
By loggedUser = By.xpath("//a[contains(text(),'Logged in as')]");
By deleteBtn = By.xpath("//a[contains(text(),'Delete Account')]");

public DeleteAccountPage(WebDriver driver){

this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(15));

}

public void login(String userEmail,String userPassword){

wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();

wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(userEmail);

driver.findElement(password).sendKeys(userPassword);

WebElement loginButton = driver.findElement(loginBtn);

JavascriptExecutor js = (JavascriptExecutor) driver;

js.executeScript("arguments[0].scrollIntoView(true);", loginButton);

try{
Thread.sleep(2000);
}catch(Exception e){}

js.executeScript("arguments[0].click();", loginButton);

}

public boolean verifyLogin(){

return wait.until(
ExpectedConditions.visibilityOfElementLocated(loggedUser)).isDisplayed();

}

public void deleteAccount(){

WebElement delete =
wait.until(ExpectedConditions.visibilityOfElementLocated(deleteBtn));

JavascriptExecutor js = (JavascriptExecutor) driver;

js.executeScript("arguments[0].click();", delete);

}

}