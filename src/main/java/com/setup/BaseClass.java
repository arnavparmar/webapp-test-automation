package com.setup;

import com.driverManager.DriverManager;
import com.utilities.ReadConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

    public static WebDriver driver;
    ReadConfig readConfig = new ReadConfig();
    public String getURL = readConfig.getApplicationURL();
    public String username = readConfig.getUserName();
    public String password = readConfig.getPassword();

    public void initializeDriver() {
        driver = new ChromeDriver();
        DriverManager.setDriver(driver);
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
    }
}
