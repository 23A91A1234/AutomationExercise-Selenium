
package com.automation.tests;

import com.automation.pages.LoginSignupPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginSignupTest {

    WebDriver driver;
    LoginSignupPage page;

    // Replace these with your actual registered account details
    String validEmail = "putsalameenakshi16@gmail.com";
    String validPassword = "Lucky@123";

    // Use an email that is already registered on the website
    String existingEmail = "putsalameenakshi16@gmail.com";

    @BeforeMethod
    public void setUp() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/");

        Thread.sleep(2000);

        page = new LoginSignupPage(driver);

        page.clickSignupLogin();
    }

    // Test 1: Verify Login / Signup page
    @Test
    public void testLoginSignupPage() {

        Assert.assertTrue(
                page.isLoginEmailDisplayed(),
                "Login page is not displayed"
        );
    }

    // Test 2: Valid login
    @Test
    public void testValidLogin() throws InterruptedException {

        page.enterLoginEmail(validEmail);

        page.enterLoginPassword(validPassword);

        page.clickLoginButton();

        Assert.assertTrue(
                page.isLoggedIn(),
                "Login failed. Check your email and password."
        );
    }

    // Test 3: Invalid login
    @Test
    public void testInvalidLogin() throws InterruptedException {

        page.enterLoginEmail("wronguser123@gmail.com");

        page.enterLoginPassword("WrongPassword123");

        page.clickLoginButton();

        String error = page.getLoginErrorMessage();

        Assert.assertTrue(
                error.toLowerCase().contains("incorrect"),
                "Invalid login error message was not displayed"
        );
    }

    // Test 4: Signup with a new email
    @Test
    public void testNewUserSignup() throws InterruptedException {

        String newEmail = "automation"
                + System.currentTimeMillis()
                + "@gmail.com";

        page.enterSignupName("Automation User");

        page.enterSignupEmail(newEmail);

        page.clickSignupButton();

        Assert.assertTrue(
                page.isAccountInformationDisplayed(),
                "Signup did not reach the Account Information page"
        );
    }

    // Test 5: Signup with an existing email
    @Test
    public void testSignupWithExistingEmail() throws InterruptedException {

        page.enterSignupName("Existing User");

        page.enterSignupEmail(existingEmail);

        page.clickSignupButton();

        Assert.assertTrue(
                page.hasSignupError(),
                "Existing email error was not displayed"
        );
    }

    // Test 6: Logout
    @Test
    public void testLogout() throws InterruptedException {

        page.enterLoginEmail(validEmail);

        page.enterLoginPassword(validPassword);

        page.clickLoginButton();

        Assert.assertTrue(
                page.isLoggedIn(),
                "Login failed, so logout cannot be tested"
        );

        page.clickLogout();

        Assert.assertTrue(
                page.isLoginEmailDisplayed(),
                "Logout was not successful"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
