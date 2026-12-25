Feature: Plan a trip across Cairo

  Background:
    Given I plan a trip from "Maadi" to "Khan El-Khalili"

  Scenario: The fastest trip changes from Line 1 to Line 3
    Then the first trip uses "M1, M3"
    And the first trip has "1 change"

  Scenario: Leaving the metro out gives trips by bus
    When I leave out the "Metro"
    Then no trip uses "M1"
    And there is at least one trip

  Scenario: The same place twice is explained
    When I change the destination to "Maadi"
    Then I am asked to choose two different places
