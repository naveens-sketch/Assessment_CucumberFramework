package com.orangehrm.stepdefinitions;

import com.orangehrm.hooks.Hooks;
import com.orangehrm.pages.MyInfoPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class MyInfoSteps {
    WebDriver driver = Hooks.getDriver();
    MyInfoPage myInfoPage;

    @When("I navigate to My Info section")
    public void i_navigate_to_my_info_section() {
        myInfoPage = new MyInfoPage(driver);
        myInfoPage.navigateToMyInfo();
        Hooks.getExtentTest().info("Navigated to My Info section");
    }

    @Then("My Info page should be displayed")
    public void my_info_page_should_be_displayed() {
        Assert.assertTrue(myInfoPage.isMyInfoPageDisplayed(), "My Info page is not displayed");
        Hooks.getExtentTest().pass("My Info page is displayed successfully");
    }
}