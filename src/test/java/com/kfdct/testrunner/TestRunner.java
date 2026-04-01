package com.kfdct.testrunner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;

import com.kfdct.webdriverManager.CutomizeTestNGCucmberRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = "src/test/resources/Feature",
				//tags = "@KFDctLoginNavigate or @KFDCTOnboardingCreatesubsidiary",
				tags = "@KFDCTsmoketest",
	
	glue = {"com.kfdct.stepdefinitions"},
		plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }
		
		)

public class TestRunner extends CutomizeTestNGCucmberRunner {
	
	 @AfterClass  
	 public void after_class()  
	 {  
	     System.out.println("The above are the automation testing tools");  
	 } 
}