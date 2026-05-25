Feature: Login Page Feature

Scenario: forgot password link
Given user is on the login page
Then forgot password link should be displayed

Scenario: Login with valid credentials
Given user is on the login page
When user enters the username "thivyaprakas24@gmail.com"
And user enters the password "Thivya@1234"
And user clicks the login button
Then user get the heading  of the page
And the heading  should be "Welcome Thoraipakkam OMR Branch, Please Choose ..."
