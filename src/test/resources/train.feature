Feature: Book train Ticket
Scenario: User searches for  ticket
    Given user launches the Chrome browser
    When user opens the URL "https://www.ixigo.com/"
    And user handles the popup
    And select train option
    And user enters the Enter origin city
    And user selects the Enter origin city from the suggestion list
    And user enters the Enter destination city
    And user selects the Enter destination city from the suggestion list
    And user selects travel date "August 2026"  "25"
    Then user clicks on the Search button