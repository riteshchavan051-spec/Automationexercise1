package tests;

import base.BaseTest;
import pages.SignupPage;

import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

@Test
public void verifySignup(){

SignupPage signup = new SignupPage(driver);

signup.clickSignupLogin();

signup.enterName("Ritesh");
signup.enterEmail("ritesh1234@gmail.com");
signup.clickSignup();

signup.selectTitle();
signup.enterPassword("test123");

signup.enterFirstName("Ritesh");
signup.enterLastName("Chavan");
signup.enterAddress("Pune Maharashtra");

signup.enterState("Maharashtra");
signup.enterCity("Pune");
signup.enterZipcode("411001");
signup.enterMobile("9876543210");

signup.clickCreateAccount();

}

}