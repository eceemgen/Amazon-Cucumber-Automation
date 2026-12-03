Feature: I want to verify login functionalities

Scenario: Invalid login with mail
Given I am a user of "amazon.com"
When I log in using invalid credentials
Then I should not be logged in

Scenario: Invalid login with mobile number
Given I am a user of website "amazon.com"
When I log in using invalid mobile number
Then I should not be logged in to website

Scenario: Invalid login without credentials
Given I am a user of this "amazon.com" website
When I log in without any credentials
Then I should not be logged in to related website