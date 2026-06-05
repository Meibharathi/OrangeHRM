package org.pages;

import org.actiondriver.ActionDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Properties;

public class HomePage {

    private ActionDriver actionDriver;

    private By adminTab = By.xpath("//span[text()='Admin']");
    private By userDropdown = By.className("oxd-userdropdown-name");
    private By logout = By.xpath("//a[text()='Logout']");
    private By logo = By.xpath("//div[@class='oxd-brand-banner']/child::img");

    public HomePage(WebDriver driver, Properties prop) {
        this.actionDriver = new ActionDriver(driver,prop);
    }

    public boolean isAdminTabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean verifyLogo() {
        return actionDriver.isDisplayed(logo);
    }

    public void logout() {
        actionDriver.click(userDropdown);     // open dropdown
        actionDriver.click(logout);           // now click logout
    }
}