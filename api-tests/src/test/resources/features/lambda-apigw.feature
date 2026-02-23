Feature: Lambda API Gateway Mock

  Scenario: Call lambda mock
    Given url baseUrl + '/lambda'
    And request { name: 'Yashu' }
    When method post
    Then status 200
    And match response.greeting == 'Hello Yashu'