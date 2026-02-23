Feature: Login and view dashboard

  Scenario: Successful login and verify dashboard details
    Given the user is on the login page
    When the user logs in with username "user1" and password "pass123"
    Then the dashboard should be displayed
    And the account balance should be "$5,000"
    And the dashboard should show 3 recent transactions