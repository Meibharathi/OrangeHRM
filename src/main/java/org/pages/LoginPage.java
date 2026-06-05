package org.pages;

import org.actiondriver.ActionDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Properties;

public class LoginPage {

    private ActionDriver actionDriver;
    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public LoginPage(WebDriver driver, Properties prop) {
        this.actionDriver = new ActionDriver(driver, prop);
    }

    public void login(String user, String pass) {
        actionDriver.enterText(username, user);
        actionDriver.enterText(password, pass);
        actionDriver.click(loginBtn);
    }

    public boolean isErrorMsg() {
        return actionDriver.isDisplayed(errorMessage);
    }


    public String getErrorMsgText() {
        return actionDriver.getText(errorMessage);
    }


    public void verifyErrorMsg(String expectedError) {
        actionDriver.compareText(errorMessage, expectedError);
    }
}