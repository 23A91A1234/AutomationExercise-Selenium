
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.CheckoutPage;
import com.automation.pages.LoginSignupPage;
import com.automation.pages.ProductDetailsPage;
import com.automation.pages.CartPage;
import com.automation.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutAndPlaceOrder() {

        // Step 1: Create a temporary account
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        String uniqueSuffix = String.valueOf(System.currentTimeMillis());
        String email = "test-" + uniqueSuffix + "@example.com";
        String password = "Test@12345";

        loginPage.open();
        loginPage.signup("Automation", email, password);
        Assert.assertTrue(loginPage.isAccountCreated(), "Account creation failed");
        loginPage.continueAfterSignup();

        // Step 2: Add a product to cart
        ProductDetailsPage productPage =
                new ProductDetailsPage(driver);

        productPage.addFirstProductToCart();

        // Step 3: Open cart and proceed to checkout
        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();
        cartPage.proceedToCheckout();

        // Step 4: Verify checkout page
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertTrue(
                checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page was not displayed"
        );

        // Step 5: Verify addresses
        Assert.assertFalse(
                checkoutPage.getDeliveryAddress().isEmpty(),
                "Delivery address is empty"
        );

        Assert.assertFalse(
                checkoutPage.getBillingAddress().isEmpty(),
                "Billing address is empty"
        );

        // Step 6: Enter comment and place order
        checkoutPage.enterOrderComment(
                "Please deliver the order safely."
        );

        checkoutPage.clickPlaceOrder();

        // Step 7: Enter payment details
        checkoutPage.enterPaymentDetails(
                "Automation Tester",
                "4111111111111111",
                "123",
                "12",
                "2030"
        );

        checkoutPage.clickPayAndConfirmOrder();

        // Step 8: Verify order confirmation
        Assert.assertTrue(
                checkoutPage.isOrderConfirmed(),
                "Order confirmation was not displayed"
        );
    }
}
