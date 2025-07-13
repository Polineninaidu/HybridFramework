Feature: Validate Home Page
  Scenario: Open the base URL & Check the base title
    Given the user opens the application
    Then the page title should contain "OrangeHRM"
