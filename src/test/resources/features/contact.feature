@regression
Feature: Contact and lead pathways

  Scenario: Contact area exposes CTAs and inquiry affordances
    Given the user is on the Dynamgenix homepage
    When the user scrolls to the contact segment
    Then a contact or conversation section should be visible
    And at least one high-intent CTA such as Talk, Trial, or Submit should be available
