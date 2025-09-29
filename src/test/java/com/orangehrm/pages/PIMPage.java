
package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class PIMPage {
    WebDriver driver;
    WebDriverWait wait;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By pimTab = By.xpath("//span[text()='PIM']");
    By addEmployeeBtn = By.xpath("(//button[contains(@class,'oxd-button oxd-button--medium')])[3]");
    By employeeListTab = By.xpath("//a[text()='Employee List']");

    // Add Employee Elements
    By firstNameInput = By.name("firstName");
    By middleNameInput = By.name("middleName");
    By lastNameInput = By.name("lastName");
    By employeeIdInput = By.xpath("//label[text()='Employee Id']/following::input[1]");
    By saveButton = By.xpath("//button[@type='submit']");
    By successToast = By.xpath("//p[text()='Success']");

    public void goToAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(pimTab)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
    }

    public void addEmployee(String firstName, String middleName, String lastName, String employeeId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(middleNameInput).sendKeys(middleName);
        driver.findElement(lastNameInput).sendKeys(lastName);

        WebElement empIdField = driver.findElement(employeeIdInput);
        empIdField.clear();
        empIdField.sendKeys(employeeId);

        driver.findElement(saveButton).click();


        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(successToast),
                ExpectedConditions.urlContains("viewPersonalDetails")
        ));
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
            return driver.findElement(successToast).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToEmployeeList() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(employeeListTab)).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h5[text()='Employee Information']")));
        } catch (Exception e) {
            System.out.println("Error navigating to employee list: " + e.getMessage());
        }
    }

    public void searchEmployeeByName(String firstName, String lastName) {
        try {
            By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");
            WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameField));
            nameField.clear();
            nameField.sendKeys(firstName);

            By autoCompleteOption = By.xpath("//div[@role='option']//span[contains(text(),'" + firstName + "')]");
            try {
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(autoCompleteOption));
                option.click();
            } catch (Exception e) {
                System.out.println("Autocomplete not available, proceeding with direct search");
            }

            By searchBtn = By.xpath("//button[@type='submit']");
            wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='oxd-table-card']")),
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='No Records Found']"))
            ));

        } catch (Exception e) {
            System.out.println("Error during search: " + e.getMessage());
        }
    }

    public boolean isEmployeeFoundInSearch() {
        try {
            List<WebElement> noRecordsMsg = driver.findElements(By.xpath("//span[text()='No Records Found']"));
            if (noRecordsMsg.size() > 0) {
                System.out.println("No records found message displayed");
                return false;
            }

            List<WebElement> tableRows = driver.findElements(By.xpath("//div[@class='oxd-table-card']"));
            System.out.println("Search results found: " + tableRows.size() + " rows");

            return tableRows.size() > 0;

        } catch (Exception e) {
            System.out.println("Error checking search results: " + e.getMessage());
            return false;
        }
    }
}
