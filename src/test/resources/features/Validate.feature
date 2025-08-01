Feature: Validate robo form with multiple data

  Scenario Outline: To validate with deferent test data
    Given the user opens the application
    Then the user fills the form with data index <index>
    Examples:
      | index |
      | 0     |
      | 1     |
      | 2     |

  Scenario: To test User ID
    When Enter User ID
    When User enter verification code