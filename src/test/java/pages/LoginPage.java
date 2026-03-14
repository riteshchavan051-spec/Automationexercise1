package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

WebDriver driver;

By loginBtn = By.linkText("Signup / Login");
By email = By.name("email");
By password = By.name("password");
By submit = By.xpath("//button[text()='Login']");

public LoginPage(WebDriver driver){

this.driver = driver;

}

public void clickLogin(){

driver.findElement(loginBtn).click();

}

public void enterEmail(String userEmail){

driver.findElement(email).sendKeys(userEmail);

}

public void enterPassword(String userPassword){

driver.findElement(password).sendKeys(userPassword);

}

public void clickSubmit(){

driver.findElement(submit).click();

}

}