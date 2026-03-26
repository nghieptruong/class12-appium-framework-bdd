Feature: Login Feature
  As a registered user
  I want to login to application
  So that I can access my dashboard/my profile

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logins with username "bod@example.com" and password "10203040"
    Then the user should be redirected to Catalog page


  Scenario: Failed login with invalid credentials (empty)
    Given the user is on the login page
    When the user logins with username "" and password ""
    Then validation error message "Username is required" displays