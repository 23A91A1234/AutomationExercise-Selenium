package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartTable = By.id("cart_info_table");
    By productNames = By.cssSelector(".cart_description h4 a");
    By productPrices = By.cssSelector(".cart_price p");
    By productQuantities = By.cssSelector(".cart_quantity button");
    By cartRows = By.cssSelector("#cart_info_table tbody tr");
    By removeButtons = By.cssSelector(".cart_quantity_delete");
    By checkoutButton = By.cssSelector("#do_action a[href='/checkout']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCartDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartTable)
        ).isDisplayed();
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> elements = driver.findElements(productNames);

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    public List<String> getProductPrices() {

        List<String> prices = new ArrayList<>();

        List<WebElement> elements = driver.findElements(productPrices);

        for (WebElement element : elements) {
            prices.add(element.getText());
        }

        return prices;
    }

    public List<String> getProductQuantities() {

        List<String> quantities = new ArrayList<>();

        List<WebElement> elements = driver.findElements(productQuantities);

        for (WebElement element : elements) {
            quantities.add(element.getText());
        }

        return quantities;
    }

    public boolean isProductPresent(String productName) {
        return getProductNames().contains(productName);
    }

    public void removeProduct(String productName) {

        List<WebElement> rows = driver.findElements(cartRows);

        for (WebElement row : rows) {

            String name = row.findElement(
                    By.cssSelector(".cart_description h4 a")
            ).getText();

            if (name.equals(productName)) {

                row.findElement(
                        By.cssSelector(".cart_quantity_delete")
                ).click();

                wait.until(ExpectedConditions.stalenessOf(row));
                break;
            }
        }
    }

    public void proceedToCheckout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton)
        ).click();
    }
}

