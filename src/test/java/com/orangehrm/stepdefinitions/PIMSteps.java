package com.orangehrm.stepdefinitions;

import com.orangehrm.hooks.Hooks;
import com.orangehrm.pages.PIMPage;
import com.orangehrm.pages.DashboardPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PIMSteps {
    WebDriver driver = Hooks.getDriver();
    PIMPage pimPage;
    DashboardPage dashboardPage;

    @When("I navigate to PIM module")
    public void i_navigate_to_pim_module() {
        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToPIM();
        Hooks.getExtentTest().info("Navigated to PIM module");
    }

    @And("I navigate to PIM and click Add Employee")
    public void i_navigate_to_pim_and_click_add_employee() {
        pimPage = new PIMPage(driver);
        pimPage.goToAddEmployee();
        Hooks.getExtentTest().info("Clicked on Add Employee in the PIM section");
    }

    @When("I click on Add Employee")
    public void i_click_on_add_employee() {
        pimPage = new PIMPage(driver);
        pimPage.goToAddEmployee();
        Hooks.getExtentTest().info("Clicked on Add Employee");
    }


    @Then("I should see employee success message")
    public void i_should_see_employee_success_message() {
        Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Employee success message is not displayed");
        Hooks.getExtentTest().pass("Employee creation success message displayed");
    }

    @Then("I should see a success message confirming employee creation")
    public void i_should_see_success_message() {
        boolean success = pimPage.isSuccessMessageDisplayed();
        Assert.assertTrue(success, "Success message not displayed after adding employee.");
        Hooks.getExtentTest().info("Success message is validated");
    }

    @Then("employee should be created in the system")
    public void employee_should_be_created_in_the_system() {
        Assert.assertTrue(pimPage.isSuccessMessageDisplayed(), "Employee creation validation failed");
        Hooks.getExtentTest().pass("Employee successfully created in the system");
    }

    // Simplified employee list steps
    @When("I navigate to employee list")
    public void i_navigate_to_employee_list() {
        if (pimPage == null) {
            pimPage = new PIMPage(driver);
        }
        pimPage.navigateToEmployeeList();
        Hooks.getExtentTest().info("Navigated to employee list");
    }

    @Then("employee list page should be accessible")
    public void employee_list_page_should_be_accessible() {
        // Simple check - just verify we can access the page
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim") || currentUrl.contains("viewEmployeeList"),
                "Not on employee list page. Current URL: " + currentUrl);
        Hooks.getExtentTest().pass("Employee list page is accessible");
    }

    private String searchFirstName;
    private String searchLastName;

    @When("I add an employee with first name {string}, middle name {string}, last name {string}, and employee id {string}")
    public void i_add_an_employee_with_details(String firstName, String middleName, String lastName, String employeeId) {
        if (pimPage == null) {
            pimPage = new PIMPage(driver);
        }
        pimPage.addEmployee(firstName, middleName, lastName, employeeId);

        // Store names for later search
        searchFirstName = firstName;
        searchLastName = lastName;

        Hooks.getExtentTest().info("Added employee: " + firstName + " " + lastName + " with ID: " + employeeId);
    }

    @When("I search for the created employee")
    public void i_search_for_the_created_employee() {
        if (pimPage == null) {
            pimPage = new PIMPage(driver);
        }
        pimPage.searchEmployeeByName(searchFirstName, searchLastName);
        Hooks.getExtentTest().info("Searched for employee: " + searchFirstName + " " + searchLastName);
    }

    @Then("search results should contain the employee")
    public void search_results_should_contain_the_employee() {
        Assert.assertTrue(pimPage.isEmployeeFoundInSearch(),
                "Employee not found in search results");
        Hooks.getExtentTest().pass("Employee found successfully in search results");
    }
}