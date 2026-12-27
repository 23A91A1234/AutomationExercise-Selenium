
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    // Checkout page locators
    private final By deliveryAddress = By.id("address_delivery");
    private final By billingAddress = By.id("address_invoice");
    private final By orderSummary = By.id("cart_info");
    private final By commentBox = By.name("message");
    private final By placeOrderButton =
            By.cssSelector("a[href='/payment']");

    // Payment page locators
    private final By nameOnCard = By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By cvc = By.name("cvc");
    private final By expiryMonth = By.name("expiry_month");
    private final By expiryYear = By.name("expiry_year");
    private final By payButton =
            By.cssSelector("button[data-qa='pay-button']");

    private final By orderConfirmation =
            By.xpath("//*[contains(text(),'order has been confirmed') "
                    + "or contains(text(),'order has been placed successfully')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Verify checkout page
    public boolean isCheckoutPageDisplayed() {
        return isDisplayed(deliveryAddress)
                && isDisplayed(billingAddress)
                && isDisplayed(orderSummary);
    }

    // Get delivery address
    public String getDeliveryAddress() {
        return getText(deliveryAddress);
    }

    // Get billing address
    public String getBillingAddress() {
        return getText(billingAddress);
    }

    // Enter order comment
    public void enterOrderComment(String comment) {
        type(commentBox, comment);
    }

    // Click Place Order
    public void clickPlaceOrder() {
        click(placeOrderButton);
    }

    // Enter payment details
    public void enterPaymentDetails(
            String name,
            String card,
            String securityCode,
            String month,
            String year) {

        type(nameOnCard, name);
        type(cardNumber, card);
        type(cvc, securityCode);
        type(expiryMonth, month);
        type(expiryYear, year);
    }

    // Confirm payment
    public void clickPayAndConfirmOrder() {
        click(payButton);
    }

    // Verify order confirmation
    public boolean isOrderConfirmed() {
        return isDisplayed(orderConfirmation);
    }
}
