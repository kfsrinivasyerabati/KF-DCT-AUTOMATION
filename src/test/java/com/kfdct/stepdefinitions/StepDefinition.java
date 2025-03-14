package com.kfdct.stepdefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.kfdct.manager.PageObjectManager;
import com.kfdct.utils.common.CommonVariable;
import com.kfdct.webdriverManager.DriverManager;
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
		 driver.get(CommonVariable.PRODUSURL);
		derivedPage.getLoginPage().LanuchApp();

	}

	@When("^Provide username and password to login page$")
	public void provide_username_and_password_to_login_page() throws Throwable {
		derivedPage.getLoginPage().provide_username_and_password_to_login_page();
	}

	@Then("^Verify the landing page$")
	public void verify_the_landing_page() throws Throwable {
		derivedPage.getLoginPage().verify_the_landing_page();
	}
	
	@Given("^Click on the menu item$")
	public void click_on_the_menu_item() throws Throwable {
		derivedPage.getLoginPage().click_on_the_menu_item();
	}
	@Then("^Navigate to the KFDCT page$")
	public void navigate_to_the_kfdct_page() throws Throwable {
		derivedPage.getLoginPage().navigate_to_the_KFDCT_page();
	}


	@Then("^Navigate to the KF-Pay page$")
	public void navigate_to_the_kfpay_page() throws Throwable {
		derivedPage.getLoginPage().navigate_to_the_kfpay_page();
	}
	
	
}