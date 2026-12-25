Feature: Order catering

  Scenario: A guest pays 20% less
    Given I start a new catering order as a guest
    When I add
      | Red Bull      |
      | Mini Hawawshi |
      | Pizza         |
      | Ice Cream     |
    Then I pay "158.4 EGP"

  Scenario: A member pays full price and gets free items
    Given I start a new catering order as a member
    When I add
      | Pepsi           |
      | Shrimp Konafa   |
      | Chicken Piccata |
      | Oreo Madness    |
    Then I pay "243 EGP"
    And the order includes a free "Mango juice"
