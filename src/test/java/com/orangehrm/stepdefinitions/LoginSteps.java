package com.orangehrm.stepdefinitions;

import com.orangehrm.hooks.Hooks;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.DashboardPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    WebDriver driver = Hooks.getDriver();
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orangehrm_login_page() {
        loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
        Hooks.getExtentTest().info("Successfully navigated to OrangeHRM login page");
    }

    @When("I enter valid credentials")
    public void i_enter_valid_credentials() {
        loginPage.loginWithValidCredentials();
        Hooks.getExtentTest().info("Entered valid username and password");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.loginToOrangeHRM(username, password);
        Hooks.getExtentTest().info("Entered username: " + username + " and password");
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard is not displayed after login");
        Hooks.getExtentTest().pass("Login successful - Dashboard is displayed");
    }

    @Then("I should see login error message {string}")
    public void i_should_see_login_error_message(String expectedMessage) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message is not displayed");
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage), "Expected error message not found. Actual: " + actualMessage);
        Hooks.getExtentTest().info("Verified error message: " + actualMessage);
    }

    @Then("login button should remain enabled")
    public void login_button_should_remain_enabled() {
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button is not enabled");
        Hooks.getExtentTest().info("Login button remains enabled after failed login");
    }
}