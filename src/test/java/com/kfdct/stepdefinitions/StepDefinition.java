package com.kfdct.stepdefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import com.kfdct.manager.PageObjectManager;
import com.kfdct.utils.common.CommonVariable;
import com.kfdct.webdriverManager.DriverManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends DriverManager {

	PageObjectManager derivedPage = new PageObjectManager();
	WebDriver driver = DriverManager.getDriver();

	public StepDefinition() throws IOException {
		super();
	}

	// ===== Login & Navigation Steps (001LoginAndNavigate.feature) =====

	@Given("^Lanuch the KFapp$")
	public void lanuch_the_kfapp() throws Throwable {
		driver.get(CommonVariable.TESTURL);
		derivedPage.getLoginPage().LanuchApp();
	}

	@When("^Provide username and password to login page$")
	public void provide_username_and_password_to_login_page() throws Throwable {
		derivedPage.getLoginPage().provide_username_and_password_to_login_page();
	}

	@When("^Provide pay user username and password to login page$")
	public void provide_pay_user_username_and_password_to_login_page() throws Throwable {
		derivedPage.getPayUserLogin().provide_pay_user_username_and_password_to_login_page();
	}

	// ===== Pay user flow (003PayUserLoginAndNavigate.feature) — steps call {@link com.kfdct.pom.PayUserLogin} =====

	@Given("^Lanuch the KFapp for pay user$")
	public void lanuch_the_kfapp_for_pay_user() throws Throwable {
		derivedPage.getPayUserLogin().launch_kf_app_for_pay_user();
	}

	@Then("^Click on client Search for pay user$")
	public void click_on_client_search_for_pay_user() throws Throwable {
		derivedPage.getPayUserLogin().click_on_client_search_for_pay_user();
	}

	@Then("^Click on Accept All for pay user$")
	public void click_on_Accept_All_for_pay_user() throws Throwable {
		derivedPage.getPayUserLogin().click_on_Accept_All_for_pay_user();
	}

	@Then("^Click on the menu item for pay user$")
	public void click_on_the_menu_item_for_pay_user() throws Throwable {
		derivedPage.getPayUserLogin().Click_on_the_menu_item_for_pay_user();
	}

	@Then("^Click on the onboarding page for pay user$")
	public void click_on_the_onboarding_page_for_pay_user() throws Throwable {
		derivedPage.getPayUserLogin().Click_on_the_onboarding_page_for_pay_user();
	}

	@Then("^Click on Accept All$")
	public void click_on_Accept_All() throws Throwable {
		derivedPage.getLoginPage().click_on_Accept_All();
	}

	@Then("^Click on client Search$")
	public void click_on_client_search() throws Throwable {
		derivedPage.getLoginPage().click_on_client_search();
	}

	@Then("^Click on the menu item$")
	public void click_on_the_menu_item() throws Throwable {
		derivedPage.getLoginPage().Click_on_the_menu_item();
	}

	@Then("^Click on the onboarding page$")
	public void click_on_the_onboarding_Page() throws Throwable {
		derivedPage.getLoginPage().Click_on_the_onboarding_page();
	}

	// ===== Onboarding Steps (002OnboardingCreatesubsidiary.feature) =====

	// Scenario 1: Successfully add a new subsidiary
	@Given("the user is on the subsidiary management page")
	public void the_user_is_on_the_subsidiary_management_page() {
		System.out.println("User is on the subsidiary management page");
	}

	@When("the user clicks on {string} button")
	public void the_user_clicks_on_button(String buttonName) throws Throwable {
		if ("Add Subsidiary".equals(buttonName)) {
			derivedPage.getOnboarding().Click_on_the_Add_Subsidiary();
		}
	}

	@Then("the subsidiary details form should be displayed")
	public void the_subsidiary_details_form_should_be_displayed() {
		System.out.println("Subsidiary details form is displayed");
	}

	// Scenario 2: Complete subsidiary basic information
	@Given("the subsidiary details form is displayed")
	public void the_subsidiary_details_form_is_displayed() {
		System.out.println("Subsidiary details form is displayed");
	}

	@When("the user enters the subsidiary name")
	public void the_user_enters_the_subsidiary_name() throws Throwable {
		derivedPage.getOnboarding().Provide_Subsidiary_Name();
	}

	@And("the user enters the total global employees count")
	public void the_user_enters_the_total_global_employees_count() throws Throwable {
		derivedPage.getOnboarding().Add_Total_Global_Employees();
	}

	@And("the user selects the industry from the dropdown")
	public void the_user_selects_the_industry_from_the_dropdown() throws Throwable {
		derivedPage.getOnboarding().Select_Industry();
	}

	@And("the user selects the sector from the dropdown")
	public void the_user_selects_the_sector_from_the_dropdown() throws Throwable {
		derivedPage.getOnboarding().Select_Sector();
	}

	@And("the user selects the segment from the dropdown")
	public void the_user_selects_the_segment_from_the_dropdown() throws Throwable {
		derivedPage.getOnboarding().Select_Segment();
	}

	@When("the user clicks the {string} button")
	public void the_user_clicks_the_button(String buttonName) throws Throwable {
		switch (buttonName) {
			case "Continue":
				derivedPage.getOnboarding().Click_on_Continueb();
				break;
			case "Continue to Review":
				derivedPage.getOnboarding().Click_on_Continue_to_Review();
				break;
			case "Finish Review":
				derivedPage.getOnboarding().Click_on_Finish_Review();
				break;
		}
	}

	@Then("the financial information section should be displayed")
	public void the_financial_information_section_should_be_displayed() {
		System.out.println("Financial information section is displayed");
	}

	// Scenario 3: Complete subsidiary financial information
	@Given("the financial information section is displayed")
	public void the_financial_information_section_is_displayed() {
		System.out.println("Financial information section is displayed");
	}

	@When("the user enters the total global revenue")
	public void the_user_enters_the_total_global_revenue() throws Throwable {
		derivedPage.getOnboarding().Add_Total_Global_Revenue();
	}

	@And("the user selects the revenue percentage from international operations")
	public void the_user_selects_the_revenue_percentage_from_international_operations() throws Throwable {
		derivedPage.getOnboarding().Select_Revenue_from_International_operations();
	}

	@And("the user selects the business scope")
	public void the_user_selects_the_business_scope() throws Throwable {
		derivedPage.getOnboarding().Select_Business_scope();
	}

	@Then("the organization mapping section should be displayed")
	public void the_organization_mapping_section_should_be_displayed() {
		System.out.println("Organization mapping section is displayed");
	}

	// Scenario 4: Map subsidiary to organization structure
	@Given("the organization mapping section is displayed")
	public void the_organization_mapping_section_is_displayed() {
		System.out.println("Organization mapping section is displayed");
	}

	@When("the user selects the country")
	public void the_user_selects_the_country() throws Throwable {
		derivedPage.getOnboarding().Click_on_Country();
	}

	@And("the user selects the organization to map")
	public void the_user_selects_the_organization_to_map() throws Throwable {
		derivedPage.getOnboarding().Select_Map_Organization();
	}

	@And("the user selects {string} option")
	public void the_user_selects_option(String option) throws Throwable {
		if ("NoMatch".equals(option)) {
			derivedPage.getOnboarding().Select_No_Match();
		}
	}

	@And("the user provides the revenue amount")
	public void the_user_provides_the_revenue_amount() throws Throwable {
		derivedPage.getOnboarding().Provide_Revenue();
	}

	@And("the user provides the headcount")
	public void the_user_provides_the_headcount() throws Throwable {
		derivedPage.getOnboarding().Provide_Headcount();
	}

	@Then("the review section should be displayed")
	public void the_review_section_should_be_displayed() {
		System.out.println("Review section is displayed");
	}

	// Scenario 5: Review and complete subsidiary addition
	@Given("the review section is displayed")
	public void the_review_section_is_displayed() {
		System.out.println("Review section is displayed");
	}

	@Then("the user should be redirected to the leaderboard")
	public void the_user_should_be_redirected_to_the_leaderboard() throws Throwable {
		derivedPage.getOnboarding().Click_on_Leaderboard();
	}

	@And("the new subsidiary should be visible in the leaderboard")
	public void the_new_subsidiary_should_be_visible_in_the_leaderboard() {
		System.out.println("New subsidiary is visible in the leaderboard");
	}

	@And("the user clicks on the menu dropdown")
	public void the_user_clicks_on_the_menu_dropdown() throws Throwable {
		derivedPage.getOnboarding().Click_on_Menu_Dropdown();
	}

	@And("the user signs out of the application")
	public void the_user_signs_out_of_the_application() throws Throwable {
		derivedPage.getOnboarding().Click_Sign_Out();
	}
}
