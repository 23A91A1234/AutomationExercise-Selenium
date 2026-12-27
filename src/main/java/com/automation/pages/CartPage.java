package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By proceedToCheckoutButton =
            By.cssSelector("a.check_out");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        driver.get("https://automationexercise.com/view_cart");
    }

    public void proceedToCheckout() {
        click(proceedToCheckoutButton);
    }
}
