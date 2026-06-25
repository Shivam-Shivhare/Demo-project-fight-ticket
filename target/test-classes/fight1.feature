Feature: Book Flight Ticket
Scenario: User searches for a flight ticket
    Given user launches the Chrome browser
    When user opens the URL "https://www.ixigo.com/"
    And user handles the popup
    And user enters the origin city
    And user selects the origin city from the suggestion list
    And user selects the destination city from the suggestion list
    And user selects travel date "August 2026"  "25"
    And user clicks on the Add Traveller button
    And user adds traveller details
    Then user clicks on the Search button
