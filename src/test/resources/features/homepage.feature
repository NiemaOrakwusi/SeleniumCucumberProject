@smoke
@regression
Feature: Homepage experience

  Scenario: Homepage loads with expected branding
    Given the user is on the Dynamgenix homepage
    Then the page should load successfully for public visitors
    And the browser title should reference Dynamgenix
    And the address bar URL should be the Dynamgenix site

  Scenario: Hero banner communicates primary value proposition
    Given the user is on the Dynamgenix homepage
    Then the hero headline should be visible above the fold

  Scenario: Primary consultation CTA is actionable
    Given the user is on the Dynamgenix homepage
    Then the primary "Talk to Dynamgenix" style CTA should be visible
    And the primary consultation CTA should be clickable
