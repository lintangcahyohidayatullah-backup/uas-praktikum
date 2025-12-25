package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPopup();
        Thread.sleep(2000);

        loginPage.login("testuser", "testpassword");
        Thread.sleep(3000);
    }
}
