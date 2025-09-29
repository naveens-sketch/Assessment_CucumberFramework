package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MyInfoPage {
    WebDriver driver;
    WebDriverWait wait;

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By myInfoTab = By.xpath("//span[text()='My Info']");
    By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public void navigateToMyInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(myInfoTab)).click();
    }

    public boolean isMyInfoPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(personalDetailsHeader));
            return driver.findElement(personalDetailsHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}