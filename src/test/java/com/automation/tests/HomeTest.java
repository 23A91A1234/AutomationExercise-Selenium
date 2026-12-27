package com.automation.tests;

import com.automation.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomeTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://automationexercise.com");
    }

    @Test(priority = 1)
    public void verifyHomeLogoDisplayed() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomeLogoDisplayed(),
                "Homepage logo is not displayed"
        );
    }

    @Test(priority = 2)
    public void verifyHomeNavigation() {
        HomePage homePage = new HomePage(driver);

        homePage.clickHome();

        Assert.assertTrue(
                homePage.isHomeLogoDisplayed(),
                "Home page navigation failed"
        );
    }

    @Test(priority = 3)
    public void verifyProductsNavigation() {
        HomePage homePage = new HomePage(driver);

        homePage.clickProducts();
        wait.until(ExpectedConditions.urlContains("products"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("products"),
                "Products page navigation failed"
        );
    }

    @Test(priority = 4)
    public void verifyCartNavigation() {
        HomePage homePage = new HomePage(driver);

        homePage.clickCart();
        wait.until(ExpectedConditions.urlContains("view_cart"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("view_cart"),
                "Cart page navigation failed"
        );
    }

    @Test(priority = 5)
    public void verifyLoginNavigation() {
        HomePage homePage = new HomePage(driver);

        homePage.clickSignupLogin();
        wait.until(ExpectedConditions.urlContains("login"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login"),
                "Login page navigation failed"
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
