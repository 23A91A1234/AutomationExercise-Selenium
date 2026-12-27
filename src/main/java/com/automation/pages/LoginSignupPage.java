package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginSignupPage extends BasePage {

    private final By signupName = By.name("name");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By password = By.id("password");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By address = By.id("address1");
    private final By country = By.id("country");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobile = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");

    public LoginSignupPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://automationexercise.com/login");
    }

    public void signup(String name, String email, String accountPassword) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);

        type(password, accountPassword);
        type(firstName, "Automation");
        type(lastName, "Tester");
        type(address, "123 Test Street");
        new Select(waitForVisibility(country)).selectByVisibleText("India");
        type(state, "Telangana");
        type(city, "Hyderabad");
        type(zipcode, "500001");
        type(mobile, "9999999999");
        click(createAccountButton);
    }

    public boolean isAccountCreated() {
        return isDisplayed(accountCreatedHeading);
    }

    public void continueAfterSignup() {
        click(continueButton);
    }

    public void login(String email, String accountPassword) {
        type(loginEmail, email);
        type(loginPassword, accountPassword);
        click(loginButton);
    }
}
