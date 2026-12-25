Feature: Book a bike repair

  Background:
    Given I am on the bike repair page

  Scenario Outline: Choosing <part> shows its price and fills in the form
    When I choose "<part>"
    Then the price is "<price>"
    And the booking form shows "<part>"

    Examples:
      | part                  | price   |
      | Wheels and tyres      | EGP 250 |
      | Chain and pedals      | EGP 320 |
      | Brakes and handlebar  | EGP 280 |
      | Frame and fork        | EGP 200 |
      | Saddle                | EGP 120 |

  Scenario: A complete request is accepted
    When I book as "Mona" with phone "+20 100 000 0000" for tomorrow
    Then I see "Demo booking complete. On a live site, this request would go to the shop."

  Scenario Outline: The form explains <problem>
    When I book as "<name>" with phone "<phone>" for <day>
    Then I see "<message>"

    Examples:
      | problem                      | name | phone            | day       | message                                     |
      | a missing name               |      | 01000000000      | tomorrow  | Enter your name.                            |
      | a phone number with 7 digits | Mona | 1234567          | tomorrow  | Enter a phone number with 8 to 15 digits.   |
      | 4 digits padded with spaces  | Mona | 1  2  3  4       | tomorrow  | Enter a phone number with 8 to 15 digits.   |
      | a phone number with letters  | Mona | 0100abc0000      | tomorrow  | Enter a phone number with 8 to 15 digits.   |
      | a date in the past           | Mona | 01000000000      | yesterday | Choose today or a later date.               |
