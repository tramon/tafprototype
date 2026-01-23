@smoke
Feature: Search stat info via API

  Narrative:
  As a 3rd party system user
  I want to download all possible dataflows via API
  So that I can learn them and have the possibility do download them in the future

  @api
  Scenario: Searching statistical data for a 'index'
    Given The user wants to have all possible UrkStat dataflows
    When The user requests all possible UrkStat dataflows
    Then The response should contain dataflows
