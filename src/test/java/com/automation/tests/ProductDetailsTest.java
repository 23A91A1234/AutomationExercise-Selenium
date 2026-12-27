package com.automation.tests;

import com.automation.pages.ProductDetailsPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class ProductDetailsTest {
    WebDriver driver;
    ProductDetailsPage productPage;

    @BeforeMethod
    public void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/products");
        productPage = new ProductDetailsPage(driver);
        productPage.clickViewProduct();
    }
    @Test
    public void verifyProductName() {

        String actualName = productPage.getProductName();
        System.out.println("Product Name: " + actualName);
        Assert.assertFalse(actualName.trim().isEmpty(), "Product name is not displayed");
    }
    @Test
    public void verifyProductPrice() {

        String actualPrice = productPage.getProductPrice();
        System.out.println("Product Price: " + actualPrice);
        Assert.assertTrue(actualPrice.contains("Rs."), "Product price is not displayed correctly");
    }
    @Test
    public void verifyProductCategory() {

        String actualCategory = productPage.getCategory();
        System.out.println("Product Category: " + actualCategory);
        Assert.assertTrue(actualCategory.contains("Category:"), "Product category is not displayed");
    }
    @Test
    public void verifyAvailability() {

        String actualAvailability = productPage.getAvailability();
        System.out.println("Availability: " + actualAvailability);
        Assert.assertTrue(actualAvailability.contains("Availability:"), "Product availability is not displayed");
    }
    @Test
    public void verifyCondition() {

        String actualCondition = productPage.getCondition();
        System.out.println("Condition: " + actualCondition);
        Assert.assertTrue(actualCondition.contains("Condition:"), "Product condition is not displayed");
    }
    @Test
    public void verifyBrand() {

        String actualBrand = productPage.getBrand();
        System.out.println("Brand: " + actualBrand);
        Assert.assertTrue(actualBrand.contains("Brand:"), "Product brand is not displayed");
    }
    @Test
    public void changeProductQuantity() {

        productPage.changeQuantity("3");
        String actualQuantity = productPage.getQuantity();
        Assert.assertEquals(actualQuantity, "3", "Product quantity is not updated");
    }
    @Test
    public void addProductToCart() {

        productPage.changeQuantity("2");
        productPage.clickAddToCart();
        Assert.assertTrue(productPage.isCartModalDisplayed(), "Cart confirmation modal is not displayed");
    }
    @Test
    public void verifyThreeProducts() {

        String[] products = {
                "Blue Top",
                "Men Tshirt",
                "Sleeveless Dress"
        };
        for (String product : products) {

            driver.get("https://automationexercise.com/products");
            productPage.closeAdPopup();
            productPage.openProduct(product);
            String actualName = productPage.getProductName();
            String normalizedActual = actualName.trim().replaceAll("\\s+", " ");
            String normalizedExpected = product.trim().replaceAll("\\s+", " ");
            Assert.assertEquals(
                    normalizedActual,
                    normalizedExpected,
                    "Product name mismatch for: " + product
            );
            System.out.println("\n================================");
            System.out.println("PRODUCT DETAILS");
            System.out.println("================================");
            System.out.println("Product Name: " + actualName);
            System.out.println("Product Price: " + productPage.getProductPrice());
            System.out.println("Category: " + productPage.getCategory());
            System.out.println("Availability: " + productPage.getAvailability());
            System.out.println("Condition: " + productPage.getCondition());
            System.out.println("Brand: " + productPage.getBrand());
            System.out.println("================================");
            productPage.clickAddToCart();
            Assert.assertTrue(productPage.isCartModalDisplayed(), product + " was not added to cart");
            System.out.println(product + " added to cart successfully");
            productPage.continueShopping();
        }
        productPage.openCart();
        for (String product : products) {
            Assert.assertTrue(productPage.isProductInCart(product), product + " is not available in cart");
            System.out.println(product + " verified successfully in cart");
        }
        System.out.println("\nAll three products are present in cart!");
    }
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}