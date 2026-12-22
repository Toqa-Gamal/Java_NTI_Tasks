@smoke
Feature: Validate Login feature

  Scenario:  Happy Login

    Given User exist in login page
    When  Customer enter username "standard_user" and password "secret_sauce"
    Then  User Already Loggined