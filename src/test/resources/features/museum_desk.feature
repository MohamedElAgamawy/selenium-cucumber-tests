Feature: Run the museum desk

  Background:
    Given I am at the museum desk

  Scenario: A new ticket opens the door once
    When I sell a ticket to "Nadia Sample"
    And I check that ticket at the door
    Then the door says "Nadia Sample can go in"
    When I check that ticket at the door
    Then the door says "has already been used"

  Scenario: An unknown ticket is refused
    When I check ticket "9999" at the door
    Then the door says "There’s no ticket 9999."
