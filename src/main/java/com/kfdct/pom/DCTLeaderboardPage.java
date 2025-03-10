package com.kfdct.pom;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.kfdct.utils.Utilities;
import com.kfdct.utils.common.CommonVariable;
import com.kfdct.webdriverManager.DriverManager;

public class DCTLeaderboardPage {
	WebDriver driver = DriverManager.getDriver();
	
	protected static final Logger LOGGER = (Logger) LogManager.getLogger();

	public void DCTLeaderboardpage() throws IOException {
		// super();
		PageFactory.initElements(driver, this);}
		// TODO Auto-generated constructor stub
		public void verify_the_landing_page() throws InterruptedException {
	}

	WebDriverWait wait = DriverManager.getWait();
	Utilities utils = new Utilities();




}
