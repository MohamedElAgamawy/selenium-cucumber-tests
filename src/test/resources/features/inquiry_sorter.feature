Feature: Sort customer messages

  Background:
    Given I am on the inquiry sorter page

  Scenario: A delivery question gets a draft with the order number
    When "Karim" writes "Where is my order ORD-1044?"
    Then the topic is "Delivery"
    And the draft reply mentions "ORD-1044"

  Scenario: A legal threat goes to a person
    When "Nour" writes "I will contact my lawyer about this refund."
    Then a person must answer because of "Urgent or legal wording"

  Scenario: A message about two topics goes to a person
    When "Dina" writes "I want a refund and a quote for a new desk."
    Then a person must answer because of "More than one topic"
