package com.orangehrm.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {

            ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");

            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("OrangeHRM Test Automation Report");
            spark.config().setReportName("Cucumber BDD Test Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "Selenium Cucumber TestNG");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "QA");
        }
        return extent;
    }
}