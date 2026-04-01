@KFDCTsmoketest
Feature: KF-App Login and Navigate

@KFDctLoginNavigate
  Scenario: Login into the Application
    Given Lanuch the KFapp
    When Provide username and password to login page
    Then Click on client Search
    Then Click on Accept All
    Then Click on the menu item 
    Then Click on the onboarding page

#@KFDctLogout
  #Scenario: Logout from the Application
  	#Given Logout from KF App