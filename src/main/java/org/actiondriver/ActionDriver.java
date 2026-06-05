package org.actiondriver;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.Properties;

public class ActionDriver {

    private WebDriver driver;
    private WebDriverWait wait;

    public ActionDriver(WebDriver driver, Properties prop) {
        this.driver = driver;
        int explicit = Integer.parseInt(prop.getProperty("explicitWait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicit));
    }

    public void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    public void enterText(By by, String value) {
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        ele.clear();
        ele.sendKeys(value);
    }

    // Added from TT1 [cite: 26]
    public String getText(By by) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        return driver.findElement(by).getText();
    }

    // Added from TT1 [cite: 27]
    public void compareText(By by, String expectedText) {
        String actual = getText(by);
        if (!actual.equals(expectedText)) {
            throw new AssertionError("Text mismatch: " + actual + " != " + expectedText);
        }
    }

    public boolean isDisplayed(By by) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForElementToBeVisible(By by) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
}