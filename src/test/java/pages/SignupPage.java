package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage {

WebDriver driver;

By signupLogin = By.linkText("Signup / Login");
By name = By.name("name");
By email = By.xpath("//input[@data-qa='signup-email']");
By signupBtn = By.xpath("//button[text()='Signup']");

By titleMr = By.id("id_gender1");
By password = By.id("password");

By days = By.id("days");
By months = By.id("months");
By years = By.id("years");

By firstName = By.id("first_name");
By lastName = By.id("last_name");
By address = By.id("address1");

By country = By.id("country");
By state = By.id("state");
By city = By.id("city");
By zipcode = By.id("zipcode");
By mobile = By.id("mobile_number");

By createAccount = By.xpath("//button[text()='Create Account']");

public SignupPage(WebDriver driver){

this.driver = driver;

}

public void clickSignupLogin(){

driver.findElement(signupLogin).click();

}

public void enterName(String username){

driver.findElement(name).sendKeys(username);

}

public void enterEmail(String useremail){

driver.findElement(email).sendKeys(useremail);

}

public void clickSignup(){

driver.findElement(signupBtn).click();

}

public void selectTitle(){

driver.findElement(titleMr).click();

}

public void enterPassword(String pass){

driver.findElement(password).sendKeys(pass);

}

public void selectDOB(){

Select day = new Select(driver.findElement(days));
day.selectByValue("10");

Select month = new Select(driver.findElement(months));
month.selectByValue("5");

Select year = new Select(driver.findElement(years));
year.selectByValue("2000");

}

public void enterFirstName(String fname){

driver.findElement(firstName).sendKeys(fname);

}

public void enterLastName(String lname){

driver.findElement(lastName).sendKeys(lname);

}

public void enterAddress(String addr){

driver.findElement(address).sendKeys(addr);

}

public void selectCountry(){

Select c = new Select(driver.findElement(country));
c.selectByVisibleText("India");

}

public void enterState(String st){

driver.findElement(state).sendKeys(st);

}

public void enterCity(String ct){

driver.findElement(city).sendKeys(ct);

}

public void enterZipcode(String zip){

driver.findElement(zipcode).sendKeys(zip);

}

public void enterMobile(String mob){

driver.findElement(mobile).sendKeys(mob);

}

public void clickCreateAccount(){

driver.findElement(createAccount).click();

}

}