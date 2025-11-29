Feature:Registration Functionalities
@Smoke
 Scenario: To verifiey registration functionality by entering valid credentiols
 Given user had opened the browser and launched the application
 When user enters vaild firstname
 And user enters valid lastname
 And user enters valid email
 And user enters valid telephonenumber
 And user enters valid password
 And user enters confirm password
 And user clicks on radiobutton
 And user clicks on private policy checkbox
 And user clicks on conformation button
 Then user should be registred