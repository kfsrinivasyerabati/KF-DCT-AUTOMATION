@KFDCTsmoketest
Feature: KF-App Login and Navigate

@KFDctLoginNavigate
  Scenario: Login into the Application
    Given Lanuch the KFapp
    When Provide username and password to login page
    Then Verify the landing page 
    When Click on the menu item 
    Then Navigate to the KFDCT page

#@KFDctLogout
  #Scenario: Logout from the Application
  	#Given Logout from KF App