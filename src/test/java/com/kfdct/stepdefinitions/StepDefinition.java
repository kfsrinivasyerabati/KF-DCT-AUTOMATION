package com.kfdct.stepdefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.kfdct.manager.PageObjectManager;
import com.kfdct.utils.common.CommonVariable;
import com.kfdct.webdriverManager.DriverManager;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.But;
public class StepDefinition extends DriverManager{

	PageObjectManager derivedPage = new PageObjectManager();
	WebDriver driver = DriverManager.getDriver();

	public StepDefinition() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	@Given("^Lanuch the KFapp$")
	public void lanuch_the_kfapp() throws Throwable {
		driver.get(CommonVariable.TESTURL);
		derivedPage.getLoginPage().LanuchApp();
	}

	@When("^Provide username and password to login page$")
	public void provide_username_and_password_to_login_page() throws Throwable {
		derivedPage.getLoginPage().provide_username_and_password_to_login_page();
}
	
	@Then("^Click on Accept All$")
	public void click_on_Accept_All() throws Throwable {
		derivedPage.getLoginPage().click_on_Accept_All();
	}
	
	
	@Then("^Click on client Search$")
	public void click_on_client_search() throws Throwable {
		derivedPage.getLoginPage().click_on_client_search();
	}
    
	//@Then("^Verify the landing page$")
	//public void verify_the_landing_page() throws Throwable {
	//	derivedPage.getLoginPage().verify_the_landing_page();
	//}
	
	@Then("^Click on the menu item$")
	public void click_on_the_menu_item() throws Throwable {
		derivedPage.getLoginPage().Click_on_the_menu_item();
	}
   

// Step for navigating to the KFOnboarding Page
    @Then("^Click on the onboarding page$")
     public void click_on_the_onboarding_Page() throws Throwable{
    	derivedPage.getLoginPage().Click_on_the_onboarding_page();
   }
    

    @Given("^Click on the Add Subsidiary$")
    public void click_on_add_Subsidiary() throws Throwable{
   	derivedPage.getOnboarding().Click_on_the_Add_Subsidiary();
  }
      
    @Then("^Add Subsidairy Name$")
    public void click_on_add_subsidiaryname() throws Throwable{
   	derivedPage.getOnboarding().Provide_Subsidiary_Name();
   }  
    @Then("^Add Total Global Employees$")
    public void click_on_Total_Gobal_Employees() throws Throwable{
   	derivedPage.getOnboarding().Add_Total_Global_Employees();
   }  
    @Then("^Select Industry$")
    public void click_on_industry() throws Throwable{
   	derivedPage.getOnboarding().Select_Industry();
   } 
    @Then("^Select Sector$")
    public void click_on_Sector() throws Throwable{
   	derivedPage.getOnboarding().Select_Sector();
   } 
    @Then("^Select Segment$")
    public void click_on_segment() throws Throwable{
   	derivedPage.getOnboarding().Select_Segment();
   }  
    @Then("^Click on Continue1$")
    public void click_on_continueb() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Continueb();
   } 
    @Then("^Add Total Global Revenue$")
    public void click_on_Total_Gobal_Revenue() throws Throwable{
   	derivedPage.getOnboarding().Add_Total_Global_Revenue();
   }  
   // @Then("^Select Governance$")
  //  public void click_on_Governance() throws Throwable{
  // 	derivedPage.getOnboarding().Select_Governance();
//  }  
    @Then("^Select Business scope$")
    public void click_on_Business_scope() throws Throwable{
   	derivedPage.getOnboarding().Select_Business_scope();
   }  
    @Then("^Select Revenue from International operations$")
    public void click_on_RIO() throws Throwable{
   	derivedPage.getOnboarding().Select_Revenue_from_International_operations();
   }   
    
    @Then("^Click on Continue2$")
    public void click_on_continuec() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Continuec();
   }  
    
    @Then("^Select Country$")
    public void click_on_country() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Country();
   }  
    
    @Then("^Select Map Organization$")
    public void click_on_map_org() throws Throwable{
   	derivedPage.getOnboarding().Select_Map_Organization();
   } 
    
    @Then("^Select NoMatch$")
    public void click_on_nomatch() throws Throwable{
   	derivedPage.getOnboarding().Select_No_Match();
   } 
    
    @Then("^Provide Revenue$")
    public void Add_Revenue() throws Throwable{
   	derivedPage.getOnboarding().Provide_Revenue();
   } 
    
    @Then("^Provide Headcount$")
    public void Add_Headcount() throws Throwable{
   	derivedPage.getOnboarding().Provide_Headcount();
   } 
   
    @Then("^Click on Continue to Review$")
    public void click_on_continuereview() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Continue_to_Review();
   }  
    
    @Then("^Click on Finish Review$")
    public void click_on_FinishReview() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Finish_Review();
   }  
    
    @Then("^Click on Leaderboard$")
    public void click_on_Leaderboard() throws Throwable{
   	derivedPage.getOnboarding().Click_on_Leaderboard();
   }  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
	    // Step for providing Total Global Revenue
	    @And("Provide Total Global Revenue {string}")
	    public void provideTotalGlobalRevenue(String globalRevenue) {
	        // Code to input Total Global Revenue
	    }

	    // Step for providing Total Global Employees
	    @And("Provide Total Global Employees {string}")
	    public void provideTotalGlobalEmployees(String employees) {
	        // Code to input Total Global Employees
	    }

	    // Step for clicking the Business Scope filter and selecting a random value
	    @And("Click on Business Scope filter and select random value")
	    public void clickOnBusinessScopeFilterAndSelectRandomValue() {
	        // Code to click on Business Scope filter and select a random value
	    }

	    // Step for clicking the Subsidiary Governance filter and selecting a random value
	    @And("Click on Subsidiary Governance filter and select random value")
	    public void clickOnSubsidiaryGovernanceFilterAndSelectRandomValue() {
	        // Code to click on Subsidiary Governance filter and select a random value
	    }

	    // Step for clicking the Industry filter and selecting a random value
	    @And("Click on Industry filter and select random value")
	    public void clickOnIndustryFilterAndSelectRandomValue() {
	        // Code to click on Industry filter and select a random value
	    }

	    // Step for clicking the Segment filter and selecting a random value
	    @And("Click on Segment filter and select random value")
	    public void clickOnSegmentFilterAndSelectRandomValue() {
	        // Code to click on Segment filter and select a random value
	    }

	    // Step for clicking the Revenues from International Operations filter and selecting a random value
	    @And("Click on Revenues from International Operations filter and select random value")
	    public void clickOnRevenuesFromInternationalOperationsFilterAndSelectRandomValue() {
	        // Code to click on Revenues from International Operations filter and select a random value
	    }

	    // Step for selecting a country
	    @Then("Select country {string}")
	    public void selectCountry(String country) {
	        // Code to select the given country from the dropdown
	    }

	    // Step for selecting "No Match" in Map my Organization
	    @And("Select {string} in Map my Organization")
	    public void selectNoMatchInMapMyOrganization(String mapOption) {
	        // Code to select "No Match" in Map My Organization
	    }

	    // Step for providing Revenue
	    @And("Provide Revenue {string}")
	    public void provideRevenue(String revenue) {
	        // Code to provide revenue value
	    }

	    // Step for providing Headcount
	    @And("Provide Headcount {string}")
	    public void provideHeadcount(String headcount) {
	        // Code to provide headcount value
	    }

	    // Step for clicking the Save button
	    @Then("Click the Save button")
	    public void clickSaveButton() {
	        // Code to click the Save button
	    }
	}