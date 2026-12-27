
package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSignupPage {

    WebDriver driver;
    WebDriverWait wait;

    // Login locators
    By loginEmail = By.xpath("//input[@data-qa='login-email']");
    By loginPassword = By.xpath("//input[@data-qa='login-password']");
    By loginButton = By.xpath("//button[@data-qa='login-button']");

    // Signup locators
    By signupName = By.xpath("//input[@data-qa='signup-name']");
    By signupEmail = By.xpath("//input[@data-qa='signup-email']");
    By signupButton = By.xpath("//button[@data-qa='signup-button']");

    // Other locators
    By signupLoginLink = By.xpath("//a[contains(.,'Signup / Login')]");
    By loginError = By.xpath("//p[contains(.,'incorrect')]");
    By signupError = By.xpath("//p[contains(.,'Email Address already exist')]");
    By loggedInUser = By.xpath("//a[contains(.,'Logged in as')]");
    By logoutButton = By.linkText("Logout");
    By accountInformation = By.xpath("//b[contains(.,'Enter Account Information')]");

    public LoginSignupPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Open Login / Signup page
    public void clickSignupLogin() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink)).click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmail));
    }

    // Login methods
    public void enterLoginEmail(String email) throws InterruptedException {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginEmail));
        element.clear();
        element.sendKeys(email);
        Thread.sleep(2000);
    }

    public void enterLoginPassword(String password) throws InterruptedException {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginPassword));
        element.clear();
        element.sendKeys(password);
        Thread.sleep(2000);
    }

    public void clickLoginButton() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        Thread.sleep(2000);
    }

    // Signup methods
    public void enterSignupName(String name) throws InterruptedException {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupName));
        element.clear();
        element.sendKeys(name);
        Thread.sleep(2000);
    }

    public void enterSignupEmail(String email) throws InterruptedException {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupEmail));
        element.clear();
        element.sendKeys(email);
        Thread.sleep(2000);
    }

    public void clickSignupButton() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(signupButton)).click();
        Thread.sleep(2000);
    }

    // Check login success or failure
    public boolean isLoggedIn() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(loggedInUser),
                ExpectedConditions.visibilityOfElementLocated(loginError)
        ));

        return !driver.findElements(loggedInUser).isEmpty();
    }

    public String getLoginErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginError)
        ).getText();
    }

    // Check duplicate signup email
    public boolean hasSignupError() {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(signupError),
                ExpectedConditions.visibilityOfElementLocated(accountInformation)
        ));

        return !driver.findElements(signupError).isEmpty();
    }

    public String getSignupErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupError)
        ).getText();
    }

    // Check whether signup reached account information page
    public boolean isAccountInformationDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountInformation)
        ).isDisplayed();
    }

    // Logout
    public void clickLogout() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmail));
    }

    public boolean isLoginEmailDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginEmail)
        ).isDisplayed();
    }
}
