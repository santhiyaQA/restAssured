Feature: Login Testing
 
  Scenario: Valid login into demo web shop application
    Given the login page is opened
    When user enters aravind.guggilla57@gmail.com as username
    And user enters aravind as password
    Then user find the demo webshop application homepage