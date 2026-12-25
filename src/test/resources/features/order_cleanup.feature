Feature: Clean messy orders

  Background:
    Given I am on the order cleanup page

  Scenario: Every order is accounted for
    When I clean the sample orders
    Then the counts are
      | Rows in the file   | 315 |
      | Clean orders       | 293 |
      | Duplicates removed | 14  |
      | Need a decision    | 8   |
    And the Excel report is ready to download

  Scenario: A messy order is put in one style
    When I clean an order with
      | Order Date | 7/3/2026   |
      | City       | al qahira  |
      | Unit Price | EGP 1,250  |
    Then the cleaned order says "Order Date: 2026-03-07"
    And the cleaned order says "City: Cairo"

  Scenario: An impossible date is not guessed
    When I clean an order with
      | Order Date | 31/02/2026 |
    Then the cleaned order says "Sent to a person. Missing or unreadable: Order Date"
