Feature: login

Scenario: checking the valid login scenario
  Given Launch the browser
  When Open the URL of the login website
  Then enter the username and password and click on submit
  And Logout from the browser