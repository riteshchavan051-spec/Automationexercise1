package tests;

import base.BaseTest;
import pages.LoginPage;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

@Test
public void verifyLogin(){

LoginPage login = new LoginPage(driver);

login.clickLogin();
login.enterEmail("ritesh123@gmail.com");
login.enterPassword("test123");
login.clickSubmit();

}

}