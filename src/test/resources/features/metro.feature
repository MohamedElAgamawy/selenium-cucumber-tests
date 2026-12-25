Feature: Find a metro route

  Background:
    Given I am on the metro page

  Scenario: A trip with one change
    When I search from "Maadi" to "Kit Kat"
    Then the trip takes "12 stops, 1 change"
    And I am told "Change to Line 3"
    And I am told "From Nasser towards Rod El-Farag Corridor or Cairo University. Get off at Kit Kat."

  Scenario: Line 3 passengers change trains at Kit Kat to reach the other branch
    When I search from "Rod El-Farag Corridor" to "Tawfikia"
    Then the trip takes "7 stops, 1 change"

  Scenario: Stations can be typed in Arabic
    When I search from "المعادي" to "السادات"
    Then the trip takes "8 stops, no changes"

  Scenario: An unknown station is explained
    When I search from "Alexandria" to "Giza"
    Then the trip takes "Choose a station from the list for “From”."
