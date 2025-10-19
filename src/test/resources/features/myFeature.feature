Feature: Login Feature Demo

    Scenario: Login with valid credentials
        Given User is on Login page
        When User enters valid username and password
        Then User should be redirected to the homepage