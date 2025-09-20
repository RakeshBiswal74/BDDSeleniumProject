Feature: Login functionality

    Scenario: Successful login with valid credentials
        Given the user is on the login page
        When the user enters valid credentials
        Then the user should be redirected to the dashboard
    
    Scenario: Unsuccessful login with invalid credentials
        Given the user is on the login page
        When the user enters invalid credentials
        Then an error message should be displayed
    
    Scenario: Password recovery
        Given the user is on the login page
        When the user clicks on "Forgot Password"
        Then the user shoul d be redirected to the password recovery page