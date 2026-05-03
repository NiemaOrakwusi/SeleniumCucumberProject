@regression
Feature: Responsive layout checks

  Scenario: Mobile navigation affordances under narrow viewport
    Given the user is on the Dynamgenix homepage
    Then mobile menu or condensed navigation should behave according to execution mode

  Scenario: Key sections remain usable on mobile emulation
    Given the user is on the Dynamgenix homepage
    Then hero and primary CTA should remain visible and usable for mobile execution mode

  Scenario: No horizontal scrollbar bleed on mobile emulation
    Given the user is on the Dynamgenix homepage
    Then layout should avoid horizontal overflow in mobile execution mode

  Scenario: Header does not collide with primary content on mobile emulation
    Given the user is on the Dynamgenix homepage
    Then the header should not overlap the first content band on mobile emulation

    Given the user is on the Dynamgenix homepage
    When the user scrolls to the footer region
    Then the footer should be displayed for mobile execution mode
