Feature: Book a gym class

  Scenario Outline: <name> tries to book "Heavy day"
    When "<name>" books the class "Heavy day"
    Then the gym says "<message>"

    Examples:
      | name       | message                    |
      | Seif Galal | You’re in. See you there.  |
      | Rana Kamel | ended                      |
      | Nobody     | can’t find                 |
