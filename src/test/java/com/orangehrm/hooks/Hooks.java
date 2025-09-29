package com.orangehrm.hooks;

import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.factory.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private static ExtentTest extentTest;

    @Before(order = 1)
    public void setUp() {
        WebDriverFactory.setDriver();
    }

    @After(order = 1)
    public void tearDown() {
        WebDriverFactory.closeDriver();
    }

    public static WebDriver getDriver() {
        return WebDriverFactory.getDriver();
    }

    public static void setExtentTest(ExtentTest test) {
        extentTest = test;
    }

    public static ExtentTest getExtentTest() {
        return extentTest;
    }
}