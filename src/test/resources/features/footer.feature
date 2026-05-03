@smoke
@regression
Feature: Footer

  Scenario: Footer is available with key references
    Given the user is on the Dynamgenix homepage
    When the user scrolls to the footer region
    Then the footer should be displayed
    And the footer should expose contact or product links
