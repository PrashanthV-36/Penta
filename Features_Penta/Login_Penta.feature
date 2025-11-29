Feature: Login Functionalities
@Smoke
 Scenario: To verifiey that user should login using registered email and password
 Given user had opened the browser and launched the application and login
 When user entered the valid email
 And user entered the valid password
 And user clicked the login button
 Then user should be in loggedin page