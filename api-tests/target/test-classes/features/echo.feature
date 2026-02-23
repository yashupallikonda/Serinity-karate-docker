Feature: Echo API

  Scenario: Call echo endpoint
    Given url baseUrl + '/echo'
    And request { message: 'hello' }
    When method post
    Then status 200
    And match response.message == 'hello'