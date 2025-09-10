Feature: User Login
  Scenario Outline: Successful login with valid credentials
  Given the user is on the login <page>
  When  user click the webinput tryout button
  Then user enter all the manadatory feilds

    Examples:
    |page|
    |"https://practice.expandtesting.com"|


