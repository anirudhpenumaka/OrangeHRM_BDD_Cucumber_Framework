Feature: Login functionality

    Scenario: Successfully login with valid credentials
        Given User launch browser
        When User opens url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        And User enters email as "Admin" and Password as "admin123"
        And Click on Login
        Then Page title should be Dashboard/ OrangeHRM
        When user click on logout link
        Then Page title should be user.login
        And close the browser
