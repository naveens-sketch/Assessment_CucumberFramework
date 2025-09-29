@orangehrm
Feature: OrangeHRM Application Testing
  As an HR administrator
  I want to test various functionalities of OrangeHRM
  So that I can ensure the application works correctly

  Background:
    Given I am on the OrangeHRM login page

  @smoke @positive
  Scenario: Successful login with valid credentials
    When I enter valid credentials
    Then I should be logged in successfully
    Then I logout from the application

  @negative @login
  Scenario: Login with invalid credentials should fail
    When I enter username "invaliduser" and password "wrongpass"
    Then I should see login error message "Invalid credentials"
    And login button should remain enabled

  @regression @employee
  Scenario: Add new employee successfully
    When I enter valid credentials
    Then I should be logged in successfully
    When I navigate to PIM module
    And I click on Add Employee
    And I add an employee with first name "Naveen", middle name "s", last name "s", and employee id "10001"
    Then I should see employee success message
    And employee should be created in the system
    Then I logout from the application

  @regression @employee @list
  Scenario: Verify PIM employee list is accessible
    When I enter valid credentials
    Then I should be logged in successfully
    When I navigate to PIM module
    When I navigate to employee list
    Then employee list page should be accessible
    Then I logout from the application

  @regression @profile @myinfo
  Scenario: Navigate to My Info section
    When I enter valid credentials
    Then I should be logged in successfully
    When I navigate to My Info section
    Then My Info page should be displayed
    Then I logout from the application

  @orangehrm @regression @search @employee @e2e
  Scenario: Create employee and search by name
    When I enter valid credentials
    Then I should be logged in successfully
    When I navigate to PIM module
    And I click on Add Employee
    And I add an employee with first name "Naveen", middle name "s", last name "s", and employee id "10001"
    Then I should see employee success message
    When I navigate to employee list
    And I search for the created employee
    Then search results should contain the employee
    Then I logout from the application