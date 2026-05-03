@regression
Feature: Header and navigation

  @smoke
  Scenario: Main navigation is visible on load
    Given the user is on the Dynamgenix homepage
    Then primary navigation should be visible with links

  Scenario: Logo returns to homepage when activated from another scroll position
    Given the user is on the Dynamgenix homepage
    When the user scrolls to the footer region
    And the user activates the header brand link to home
    Then the viewport should show top-of-page content again

  Scenario: Navigation routes to expected sections or pages
    Given the user is on the Dynamgenix homepage
    When the user selects a cybersecurity services navigation entry
    Then the user should land on services-related content in view
