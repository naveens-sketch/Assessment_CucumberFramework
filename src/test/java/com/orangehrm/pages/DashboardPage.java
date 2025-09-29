package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By userDropdown = By.xpath("//p[@class='oxd-userdropdown-name']");
    By logoutOption = By.xpath("//a[text()='Logout']");
    By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    By pimTab = By.xpath("//span[text()='PIM']");
    By adminTab = By.xpath("//span[text()='Admin']");
    By leaveTab = By.xpath("//span[text()='Leave']");
    By timeTab = By.xpath("//span[text()='Time']");

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutOption)).click();

        By loginPanel = By.xpath("//h5[text()='Login']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPanel));
    }

    public boolean isDashboardDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
            return driver.findElement(dashboardHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimTab)).click();
    }

    public void navigateToAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminTab)).click();
    }

    public void navigateToLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveTab)).click();
    }

    public void navigateToTime() {
        wait.until(ExpectedConditions.elementToBeClickable(timeTab)).click();
    }
}
