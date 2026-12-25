Feature: Encode messages

  Scenario Outline: <cipher> turns a message into code and back
    Given I choose the "<cipher>" cipher
    When I encode "ATTACKATDAWN"
    Then decoding the result gives "ATTACKATDAWN"

    Examples:
      | cipher     |
      | Caesar     |
      | Vigenère   |
      | Autokey    |
      | Rail fence |
      | Hill       |
      | DES        |
