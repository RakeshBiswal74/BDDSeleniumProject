package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BookingAccountSignInPage {
    private WebDriver driver;

    // Locators for Booking.com account sign-in page
    private By emailField = By.id("username");
    private By continueButton = By.xpath("//button[@type='submit']");
    private By passwordField = By.id("password");
    private By signInButton = By.xpath("//button[@type='submit']");
    private By errorMsg = By.cssSelector(".bui-alert__title");
    private By forgotPasswordLink = By.linkText("Forgot your password?");
    private By recoveryPageHeader = By.xpath("//h1[contains(text(),'Password recovery')]");

    public BookingAccountSignInPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openSignInPage() {
        driver.get("https://account.booking.com/sign-in");
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(continueButton).click();
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(signInButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMsg).size() > 0 && driver.findElement(errorMsg).isDisplayed();
    }

    public void clickForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
    }

    public boolean isRecoveryPageVisible() {
        return driver.findElements(recoveryPageHeader).size() > 0 && driver.findElement(recoveryPageHeader).isDisplayed();
    }
}
