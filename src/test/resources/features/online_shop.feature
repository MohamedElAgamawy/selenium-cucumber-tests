Feature: Buy from the online shop

  Background:
    Given I am in the online shop

  Scenario: Searching finds a product
    When I search the shop for "leather"
    Then the shop shows "Leather backpack"

  Scenario: The bag stops at the number in stock
    When I put "Compact camera" in the bag 5 times
    Then the bag has 4 items
    And the shop tells me "Only 4 left."
