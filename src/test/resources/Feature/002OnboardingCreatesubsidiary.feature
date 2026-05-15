@KFDCTsmoketest
Feature: Add Subsidiary to Organization

  @KFDCTOnboardingCreatesubsidiary
  Scenario: Successfully add a new subsidiary with complete organizational details
    Given the user is on the subsidiary management page
    When the user clicks on "Add Subsidiary" button
    Then the subsidiary details form should be displayed

  Scenario: Complete subsidiary basic information
    Given the subsidiary details form is displayed
    When the user enters the subsidiary name
    And the user enters the total global employees count
    And the user selects the industry from the dropdown
    And the user selects the sector from the dropdown
    And the user selects the segment from the dropdown
    And the user clicks the "Continue" button
    Then the financial information section should be displayed

  Scenario: Complete subsidiary financial information
    Given the financial information section is displayed
    When the user enters the total global revenue
    And the user selects the revenue percentage from international operations
    And the user selects the business scope
    And the user clicks the "Continue" button
    Then the organization mapping section should be displayed

  Scenario: Map subsidiary to organization structure
    Given the organization mapping section is displayed
    When the user selects the country
    And the user selects the organization to map
    And the user selects "NoMatch" option
    And the user provides the revenue amount
    And the user provides the headcount
    And the user clicks the "Continue" button
    Then the review section should be displayed

  Scenario: Review and complete subsidiary addition
    Given the review section is displayed
    When the user clicks the "Continue to Review" button
    And the user clicks the "Finish Review" button
    Then the user should be redirected to the leaderboard
    And the new subsidiary should be visible in the leaderboard
    And the user clicks on the menu dropdown
    And the user signs out of the application