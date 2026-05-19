Feature: Validate User Creation Using Post API

  @PostAPI
  Scenario: Trigger the Post API with valid request body parameters
    Given Enter NAME and JOB in request body
    When Sent the request payload to Endpoint
    Then Validate Status Code
    And Validate response body parameters
    And Create the Log File

  @PostAPIDataDriven
  Scenario Outline: Trigger the Post API with valid request body parameters For Multiple Data Sets
    Given Enter "<Name>" and "<Job>" in request body
    When Sent the request payload to Endpoint
    Then Validate Status Code
    And Validate response body parameters
    And Create the Log File for each User "<Name>"

    Examples:
      | Name      | Job    |
      | Pradip    | QA     |
      | Vaishnavi | SrQA   |
      | Sunayna   | QALead |
