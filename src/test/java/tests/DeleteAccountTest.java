package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DeleteAccountPage;

public class DeleteAccountTest extends BaseTest {

@Test
public void deleteAccountTest() throws InterruptedException {

DeleteAccountPage page = new DeleteAccountPage(driver);

/* login */

page.login("ritesh123@gmail.com","test123");

Thread.sleep(3000);

/* verify login */

Assert.assertTrue(page.verifyLogin());

Thread.sleep(2000);

/* delete account */

page.deleteAccount();

}

}