Feature: Search stat info


  @smoke
  Scenario: Searching statistical data for a 'index'
    Given The user opens an UkrStat page
    When The user gives consent to the use of all cookies
    And The user types 'index' in the main search field
    Then The user is on the search results page
    And The search results placeholder should contain 'index' query


  @smoke @failing
  Scenario: Searching statistical data for a 'index' - Negative
    Given The user opens an UkrStat page
    When The user gives consent to the use of all cookies
    And The user types '' in the main search field
    Then The user is on the search results page
    And The search results placeholder should contain 'index' query
