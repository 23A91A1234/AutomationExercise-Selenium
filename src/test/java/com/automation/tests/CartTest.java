package com.automation.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.CartPage;

import java.time.Duration;

public class CartTest {

    WebDriver driver;
    WebDriverWait wait;
    CartPage cart;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/products");

        // Add Blue Top to cart
        driver.findElement(
                By.cssSelector("a[data-product-id='1']")
        ).click();

        // Wait for product added modal
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("cartModal")
                )
        );

        // Click View Cart
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("#cartModal a[href='/view_cart']")
                )
        ).click();

        cart = new CartPage(driver);
    }

    @Test
    public void verifyCartPage() {

        Assert.assertTrue(
                cart.isCartDisplayed(),
                "Cart page is not displayed"
        );

        Assert.assertTrue(
                cart.isProductPresent("Blue Top"),
                "Blue Top is not present in cart"
        );

        System.out.println("Product Names: "
                + cart.getProductNames());

        System.out.println("Product Prices: "
                + cart.getProductPrices());

        System.out.println("Product Quantities: "
                + cart.getProductQuantities());
    }

    @Test
    public void removeProductFromCart() {

        Assert.assertTrue(
                cart.isProductPresent("Blue Top")
        );

        cart.removeProduct("Blue Top");

        Assert.assertFalse(
                cart.isProductPresent("Blue Top"),
                "Product was not removed"
        );

        System.out.println("Product removed successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}

