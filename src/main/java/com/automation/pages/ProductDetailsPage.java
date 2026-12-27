package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailsPage {

    WebDriver driver;
    WebDriverWait wait;
    By viewProduct = By.xpath(
            "//a[contains(@href,'/product_details/') " +
                    "and contains(normalize-space(.),'View Product')]" );
    By closeAdButton = By.xpath(
            "//div[@class='continue-prompt-text' " +
                    "and normalize-space()='Close']");
    By productName = By.cssSelector(
            ".product-information h2");
    By productPrice = By.cssSelector(
            ".product-information span span");
    By category = By.xpath(
            "//div[@class='product-information']//p[contains(normalize-space(.),'Category:')]");
    By availability = By.xpath(
            "//div[@class='product-information']//p[.//b[text()='Availability:']]")
    By condition = By.xpath(
            "//div[@class='product-information']//p[.//b[text()='Condition:']]");
    By brand = By.xpath(
            "//div[@class='product-information']//p[.//b[text()='Brand:']]");
    By quantity = By.id("quantity");
    By addToCartButton = By.cssSelector("button.cart");
    By cartModal = By.id("cartModal");
    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(5));
    }
    private boolean closePopupInCurrentContext() {
        List<WebElement> closeButtons = driver.findElements(closeAdButton);

        for (WebElement button : closeButtons) {
            try {
                if (button.isDisplayed() && button.isEnabled()) {
                    button.click();
                    System.out.println("Advertisement popup closed successfully");
                    return true;
                }
            } catch (StaleElementReferenceException |
                     ElementClickInterceptedException e) {
            }
        }
        return false;
    }
    public void closeAdPopup() {
        boolean popupClosed = false;
        try {
            driver.switchTo().defaultContent();
            popupClosed = closePopupInCurrentContext();
            if (!popupClosed) {
                List<WebElement> frames =
                        driver.findElements(By.tagName("iframe"));
                System.out.println(
                        "Total Iframes: " + frames.size());
                for (int i = 0; i < frames.size(); i++) {
                    try {
                        driver.switchTo().defaultContent();
                        List<WebElement> currentFrames =
                                driver.findElements(By.tagName("iframe"));
                        if (i >= currentFrames.size()) {
                            break;
                        }
                        driver.switchTo().frame(currentFrames.get(i));
                        System.out.println(
                                "Checking iframe: " + i);
                        popupClosed =
                                closePopupInCurrentContext();
                        if (popupClosed) {
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println(
                                "Could not handle iframe: " + i);
                    }
                }
            }
        } finally {
            driver.switchTo().defaultContent();
        }
        if (!popupClosed) {
            System.out.println("No advertisement popup found");
        }
    }
    public void clickViewProduct() {
        closeAdPopup();
        WebElement productLink = wait.until(
                ExpectedConditions.elementToBeClickable(viewProduct));
        try {
            productLink.click();
        } catch (ElementClickInterceptedException e) {
            closeAdPopup();
            wait.until(ExpectedConditions.elementToBeClickable(viewProduct)).click();
        }
        closeAdPopup();
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        System.out.println("Product Details page opened successfully");
    }
    public void openProduct(String productName) {
        By productCard = By.xpath(
                "//div[contains(@class,'product-image-wrapper')]"
                        + "[.//p[normalize-space()='" + productName + "']]");
        By productLink = By.xpath(
                "//div[contains(@class,'product-image-wrapper')]"
                        + "[.//p[normalize-space()='" + productName + "']]"
                        + "//a[contains(@href,'/product_details/')]"
        );
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(productCard));
        WebElement card = driver.findElement(productCard);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", card);
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(this.productName));
        System.out.println(productName + " details page opened successfully");
    }
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }
    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
    }
    public String getCategory() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(category)).getText();
    }
    public String getAvailability() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(availability)).getText();
    }
    public String getCondition() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(condition)).getText();
    }
    public String getBrand() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(brand)).getText();
    }
    public void changeQuantity(String qty) {
        WebElement quantityField = wait.until(ExpectedConditions.visibilityOfElementLocated(quantity));
        quantityField.clear();
        quantityField.sendKeys(qty);
    }
    public String getQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(quantity)).getAttribute("value");
    }
    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }
    public boolean isCartModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartModal)).isDisplayed();
    }
    public void continueShopping() {
        By continueShoppingButton = By.xpath(
                "//div[@id='cartModal']//button[contains(normalize-space(),'Continue Shopping')]");
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartModal));
        System.out.println("Continuing shopping");
    }
    public void openCart() {
        By viewCartLink = By.xpath(
                "//a[contains(@href,'/view_cart')]");
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        wait.until(ExpectedConditions.urlContains("view_cart"));
        System.out.println("Cart page opened successfully");
    }
    public boolean isProductInCart(String product) {
        By cartProduct = By.xpath(
                "//tr[.//td[contains(@class,'cart_description')]"
                        + "//a[normalize-space()='" + product + "']]"
        );
        return !driver.findElements(cartProduct).isEmpty();
    }

}