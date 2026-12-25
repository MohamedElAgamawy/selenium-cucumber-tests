Feature: Build a circuit in the logic lab

  Scenario: Switching on both inputs of a half adder carries
    Given the logic lab shows the "Half adder" example
    When I switch on "A"
    Then "Sum" is 1
    And "Carry" is 0
    When I switch on "B"
    Then "Sum" is 0
    And "Carry" is 1

  Scenario: The full adder is right for every input
    Given the logic lab shows the "Full adder" example
    Then the truth table is
      | A | B | Carry in | Carry | Sum |
      | 0 | 0 | 0        | 0     | 0   |
      | 0 | 0 | 1        | 0     | 1   |
      | 0 | 1 | 0        | 0     | 1   |
      | 0 | 1 | 1        | 1     | 0   |
      | 1 | 0 | 0        | 0     | 1   |
      | 1 | 0 | 1        | 1     | 0   |
      | 1 | 1 | 0        | 1     | 0   |
      | 1 | 1 | 1        | 1     | 1   |

  Scenario: A latch remembers after its switch goes off
    Given the logic lab shows the "SR latch" example
    When I switch on "Set"
    Then "Q" is 1
    When I switch off "Set"
    Then "Q" is 1
    When I switch on "Reset"
    Then "Q" is 0
