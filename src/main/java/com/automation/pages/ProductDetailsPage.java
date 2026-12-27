package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By addToCartButton = By.cssSelector("button.cart");
    private final By viewCartLink = By.xpath("//u[normalize-space()='View Cart']/ancestor::a");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void addFirstProductToCart() {
        driver.get("https://automationexercise.com/product_details/1");
        click(addToCartButton);
    }

    public void openCartFromModal() {
        click(viewCartLink);
    }
}
