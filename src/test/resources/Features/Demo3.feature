Feature: Create a new coffee in the coffee store
 
  Scenario: Test POST method coffee
    Given The coffee shop post method
    When The coffee response info in the form of json post
    Then The response is returned by the service to be 200