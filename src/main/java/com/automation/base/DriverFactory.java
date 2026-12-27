
package com.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    private static WebDriver driver;

    // Launch the browser
    public static void initDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    // Return the current browser instance
    public static WebDriver getDriver() {
        return driver;
    }

    // Close the browser
    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
