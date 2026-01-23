@smoke
Feature: Search stat info

  Narrative:
  As a regular data analyst
  I want to search and find indicators on the Urkstat web page
  So that i can learn them and work with them in the future

  @positive
  Scenario: Searching statistical data for a 'index'
    Given The user opens an UkrStat page
    When The user gives consent to the use of all cookies
    And The user types 'index' in the main search field
    Then The user is on the search results page
    And The search results placeholder should contain 'index' query


  @failing
  Scenario: Searching statistical data for a 'index' - Negative
    Given The user opens an UkrStat page
    When The user gives consent to the use of all cookies
    And The user types 'gdp' in the main search field
    Then The user is on the search results page
    And The search results placeholder should contain 'index' query
