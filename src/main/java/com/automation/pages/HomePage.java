package com.automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    private By homeLogo = By.xpath("//*[@id=\"header\"]/div/div/div/div[1]/div/a/img");
    private By homeLink = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[1]/a");
    private By productsLink = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a");
    private By cartLink = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a");
    private By signupLoginLink = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");

    private void clickElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.navigate().refresh();
            WebElement retryElement = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", retryElement);
        }
    }

    // Verify homepage logo
    public boolean isHomeLogoDisplayed() {
        return driver.findElement(homeLogo).isDisplayed();
    }
    // Click Home
    public void clickHome() {
        driver.findElement(homeLink).click();
    }
    // Click Products
    public void clickProducts() {
        driver.findElement(productsLink).click();
    }
    // Click Cart
    public void clickCart() {
        driver.findElement(cartLink).click();
    }
    // Click Signup/Login
    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }
}
