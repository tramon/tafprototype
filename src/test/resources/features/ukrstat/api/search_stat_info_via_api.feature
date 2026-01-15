Feature: Search stat info via API


  @smoke @api
  Scenario: Searching statistical data for a 'index'
    Given The user wants to have all possible UrkStat dataflows
    When The user requests all possible UrkStat dataflows
    Then The response should contain dataflows
