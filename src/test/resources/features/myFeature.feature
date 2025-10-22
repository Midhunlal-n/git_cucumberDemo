Feature: Login Feature Demo
//Background will be executed before each scenario - Feature level setup
Background:
    Given Browser is launched
    And Application URL is opened


	@Sanity
    Scenario: Login with valid credentials
        Given User is on Login page
        When User enters username "user" and password "1234"
        Then User should be redirected to the homepage
     
    @Regression @Sanity 
	Scenario Outline: Login with Invalid credentials
        Given User is on Login page
        When User enters username "<username>" and password "<password>"
        Then Error message "Invalid credentials" should be displayed
        Examples:
            | username | password |
            | user	   | 2222     |
            | user2    | 1234     |
            | user3    | wrong3   |
        
    @Newuser        
    Scenario: New user Registration
        Given User is on Login page
        When User enters details
        |firstname|
        |lastname|
        |bob@mail.com|
        |4444888800|
        Then Message "Registration Successful" should be displayed