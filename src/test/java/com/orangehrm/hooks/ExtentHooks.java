package com.orangehrm.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.utils.ExtentReportManager;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.util.Base64;

public class ExtentHooks {

    static ExtentReports extent = ExtentReportManager.getInstance();
    static ExtentTest test;

    @Before
    public void beforeScenario(Scenario scenario) {
        test = extent.createTest(scenario.getName());
        Hooks.setExtentTest(test);
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                TakesScreenshot ts = (TakesScreenshot) Hooks.getDriver();
                String base64Screenshot = Base64.getEncoder().encodeToString(ts.getScreenshotAs(OutputType.BYTES));
                test.fail("Scenario Failed: " + scenario.getName())
                        .addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
            } catch (Exception e) {
                test.fail("Failed to capture screenshot: " + e.getMessage());
            }
        } else {
            test.pass("Scenario Passed: " + scenario.getName());
        }
    }

    @AfterAll
    public static void afterAll() {
        extent.flush();
    }
}
