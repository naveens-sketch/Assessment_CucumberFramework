package com.orangehrm.stepdefinitions;

import com.orangehrm.hooks.Hooks;
import com.orangehrm.pages.DashboardPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;

public class CommonSteps {
    WebDriver driver = Hooks.getDriver();
    DashboardPage dashboardPage;

    @Then("I logout from the application")
    public void i_logout_from_the_application() {
        dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();
        Hooks.getExtentTest().info("Logged out successfully");
    }

    @Then("I log out from the application")
    public void i_log_out_from_the_application() {
        dashboardPage = new DashboardPage(driver);
        dashboardPage.logout();
        Hooks.getExtentTest().info("Hovered to profile and logged out successfully");
    }

    @When("I navigate to {string} module")
    public void i_navigate_to_module(String moduleName) {
        dashboardPage = new DashboardPage(driver);
        switch (moduleName.toLowerCase()) {
            case "admin":
                dashboardPage.navigateToAdmin();
                break;
            case "pim":
                dashboardPage.navigateToPIM();
                break;
            case "leave":
                dashboardPage.navigateToLeave();
                break;
            case "time":
                dashboardPage.navigateToTime();
                break;
        }
        Hooks.getExtentTest().info("Navigated to " + moduleName + " module");
    }
}