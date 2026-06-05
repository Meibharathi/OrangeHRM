package com.Test;

import org.BaseClass.BaseClass;
import org.pages.HomePage;
import org.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseClass {

     LoginPage loginPage;
     HomePage homePage;

    @BeforeMethod
    public void initPages() {
        // driver + prop are already ready from BaseClass
        loginPage = new LoginPage(driver, prop);
        homePage = new HomePage(driver,prop);
    }

    @Test
    public void verifyValidLogin() {

        loginPage.login("Admin", "admin123");

        Assert.assertTrue(
                homePage.isAdminTabVisible(),
                "Admin tab should be visible after login"
        );
        staticWait(6);
        homePage.logout();
    }
}