package stepdefinitions;

import org.openqa.selenium.WebDriver;

import testScripts.OpenURL;

import org.junit.Assert;
import io.cucumber.java.en.*;


public class LoginSteps {
    private WebDriver driver = Hooks.driver;


    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() throws InterruptedException {
    	OpenURL opener = new OpenURL(driver, "https://www.booking.com/");
        opener.login_Application();
        System.out.println("Login page opened");
        wait(1000);
        //loginPage = new LoginPage(driver);
        //dashboardPage = new DashboardPage(driver);
        //recoveryPage = new PasswordRecoveryPage(driver);
    }

    @When("the user enters valid credentials")
    public void the_user_enters_valid_credentials() {
    	System.out.println("Login page opened1");
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_the_dashboard() {
    	System.out.println("Login page opened2");
    }

    @When("the user enters invalid credentials")
    public void the_user_enters_invalid_credentials() {
    	System.out.println("Login page opened3"); // TODO: Replace with actual credentials
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
    	System.out.println("Login page opened4");
    }

    @When("the user clicks on \"Forgot Password\"")
    public void the_user_clicks_on_forgot_password() {
    	System.out.println("Login page opened5");
    }

    @Then("the user should be redirected to the password recovery page")
    public void the_user_should_be_redirected_to_the_password_recovery_page() {
    	System.out.println("Login page opened6");
    }
}