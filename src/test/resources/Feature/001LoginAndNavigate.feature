@KFDctsmoketest
Feature: KF-App Login and Navigate

@KFDctLoginNavigate @KFDctTest
  Scenario: Login into the Application
    Given Lanuch the KFapp
    When Provide username and password to login page
    Then Verify the landing page   


#@KFDctLogout
  #Scenario: Logout from the Application
  	#Given Logout from KF App