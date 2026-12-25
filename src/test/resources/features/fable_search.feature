Feature: Search the fables

  Scenario: A few words find the right fable
    When I search the fables for "fox grapes"
    Then the first fable is "The Fox and the Grapes"

  Scenario: A spelling mistake gets a suggestion
    When I search the fables for "tortoize"
    Then I am asked "Did you mean tortoise?"
