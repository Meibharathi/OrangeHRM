package org.BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.locks.LockSupport;

public class BaseClass {

    public WebDriver driver;
    public Properties prop;

    @BeforeMethod
    public void setup() throws IOException {

        // Load config
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/Confi.properties");
        prop.load(fis);

        // Launch browser
        String browser = prop.getProperty("browser");

        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Invalid browser");
        }

        // Browser setup
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(Integer.parseInt(prop.getProperty("implicitWait"))));

        driver.manage().window().maximize();
        driver.get(prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void staticWait(int i) {
        LockSupport.parkNanos(Duration.ofSeconds(i).toNanos());
    }
}