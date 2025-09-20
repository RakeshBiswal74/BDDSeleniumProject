package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BookingLoginPage {
    private WebDriver driver;

    // Locators for Booking.com login page
    private By signInButton = By.xpath("//span[text()='Sign in']");
    private By emailField = By.id("username");
    private By continueButton = By.xpath("//button[@type='submit']");
    private By passwordField = By.id("password");
    private By finalSignInButton = By.xpath("//button[@type='submit']");
    private By errorMsg = By.cssSelector(".bui-alert__title");
    private By forgotPasswordLink = By.linkText("Forgot your password?");

    public BookingLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLoginPage() {
        driver.get("https://www.booking.com/");
        driver.findElement(signInButton).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(continueButton).click();
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(finalSignInButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMsg).size() > 0 && driver.findElement(errorMsg).isDisplayed();
    }

    public void clickForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
    }
}
