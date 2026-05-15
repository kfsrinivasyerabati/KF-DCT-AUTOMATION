package com.kfdct.pom;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class LoginPage {
	WebDriver driver = DriverManager.getDriver();
	
	protected static final Logger LOGGER = (Logger) LogManager.getLogger();

	public LoginPage() throws IOException {
		// super();
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	WebDriverWait wait = DriverManager.getWait();
	Utilities utils = new Utilities();

	@FindBy(xpath = "//input[@id='email-input']")
	WebElement userNameTxt;

	@FindBy(xpath = "//input[@id='password-input']")
	WebElement passwordTxt;

	@FindBy(xpath = "//*[@id='submit-button']")
	WebElement submitBtn;

	@FindBy(xpath = "//*[@id='menu-alt1-icon']")
	WebElement homeMenuBtn;
	
	@FindBy(xpath = "//*[@id='menu-alt1-icon']")
	WebElement homeMenuBtn1;
	
	@FindBy(xpath = "//*[span[@transform='uppercase']]/div/div[1] //*[text()='Pay']")
	WebElement payBtn;
	
	@FindBy(xpath = "//*[span[@transform='uppercase']]/div/div[2]//*[text()='Data Submission']")
	WebElement DCTBtn;
	
	@FindBy(xpath = "//*[@id='nav-menu-item-562a3eb6-c158-4da1-b904-e0442328ddf0']/span[2]")
	WebElement OnboardingBtn;

	@FindBy(xpath = "//*[@id='globalHeader']/header/div[1]/div/div[3]/div[1]")
	WebElement userProfile;

	@FindBy(xpath = "//li[@class='pc-pointer border-bottom fw-semibold kfd-payh-kfheader-menu-logout subtext-sm']")
	WebElement userLogout;

	@FindBy(xpath = "//button[@class='btn submitButton']")
	WebElement nxtBtn;

	@FindBy(xpath = "//kf-icon[@class='icon pc-pointer light kf-icons kf-icon-my-profile-solid']")
	WebElement hmeLogo;

	@FindBy(xpath = "//*[contains(text(),'Logout')]")
	WebElement hmeLogout;
	
	@FindBy(xpath = "//*[@id='search-client-input-search']")
	WebElement clientsearch;
	
	@FindBy (xpath = "//*[@id='truste-consent-button']/span")
	WebElement AcceptAll;
	
	@FindBy(xpath = "//*[@id='client-e010af97-8796-4ff2-998a-1d5b46ffdebc']")
	WebElement CLM1;
	
	@FindBy(xpath = "//*[@id='client-c1d6ad1a-4025-440c-bad0-86b1b9b30af4']")
	WebElement CLM2;

	By landingPage = By.xpath("//div[@class='menu-item ng-star-inserted']");


	public void verify_the_landing_page() throws InterruptedException {
		try {
			String text = utils.readText(landingPage, driver);
			utils.delaySeconds(4);
			//System.out.println(r);
			String obj = "Dashboard";
			Assert.assertEquals(obj, text);
			ExtentCucumberAdapter.addTestStepLog("Login Successfully with the "+CommonVariable.USERNAME);	
			LOGGER.info("Verified the landing page Sucessfully");
			utils.delaySeconds(2);
			
		} catch (Exception e) {

			e.printStackTrace();
			Assert.fail(e.getMessage());
		}

	}

	public void setPassword(String passWord) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(passwordTxt)).sendKeys(passWord);
			wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
			// Test.log(Status.INFO, "Login Start Time -
			// "+Utility.currentDateTime());
			utils.delaySeconds(6);
		} catch (Exception e) {

			e.printStackTrace();
		}

	//}

	//public void click_on_the_menu_item() {
	//	try {
	//		utils.delaySeconds(5);
			/*
			 * JavascriptExecutor executor = (JavascriptExecutor) driver;
			 * executor.executeScript("arguments[0].click();", (homeMenuBtn));
			 */
			// wait.until(ExpectedConditions.elementToBeClickable(homeMenuBtn)).click();
		//	utils.jsClick(driver, homeMenuBtn);

		//} catch (Exception e) {
		//	utils.jsClick(driver,homeMenuBtn1 );
		}
	//}
 
	public void navigate_to_the_KFDCT_page() {
		try {
		utils.jsClick(driver, DCTBtn);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
//	public void navigate_to_the_Onboarding_page() {
//		try {
//		utils.jsClick(driver, OnboardingBtn);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	public void navigate_to_the_kfpay_page() {
		try {
			utils.jsClick(driver, payBtn);
			/*
			 * JavascriptExecutor executor = (JavascriptExecutor) driver;
			 * executor.executeScript("arguments[0].click();", (payBtn));
			 */
			// wait.until(ExpectedConditions.elementToBeClickable(payBtn)).click();
			// onClickByXpath(payBtn);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void closeBrowser() {
		try {
			utils.delaySeconds(5);
			utils.jsClick(driver, userProfile);
			utils.jsClick(driver, userLogout);
			//wait.until(ExpectedConditions.elementToBeClickable(userProfile)).click();
			//wait.until(ExpectedConditions.elementToBeClickable(userLogout)).click();
			utils.delaySeconds(3);
			driver.close();
			driver.quit();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
			e.printStackTrace();
		}

	}

	public void provide_username_and_password_to_login_page() {

		try {
			
			wait.until(ExpectedConditions.elementToBeClickable(userNameTxt)).sendKeys(CommonVariable.USERNAME);
			utils.jsClick(driver, submitBtn);
			ExtentCucumberAdapter.addTestStepLog(CommonVariable.USERNAME);
			
			TimeUnit.SECONDS.sleep(1);
			wait.until(ExpectedConditions.elementToBeClickable(passwordTxt)).sendKeys(CommonVariable.PASSWORD);
			
			
			try {
				utils.jsClick(driver, submitBtn);
			}catch(Exception e) {
				utils.delaySeconds(5);
				wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
			}
			//LOGGER.info("Login Successfully");
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
	
	}
	public void click_on_client_search() {
      try {
			
			wait.until(ExpectedConditions.elementToBeClickable(clientsearch)).click();
			wait.until(ExpectedConditions.elementToBeClickable(clientsearch)).sendKeys("CLM Test Company 1");
			
			TimeUnit.SECONDS.sleep(1);

			
			try {
				utils.jsClick(driver, CLM1);
			}catch(Exception e) {
				utils.delaySeconds(5);
				wait.until(ExpectedConditions.elementToBeClickable(CLM1)).click();
				}
	  } catch (Exception e) {
		e.printStackTrace();
	}
	}
	public void click_on_Accept_All() {
		      try {
					
					wait.until(ExpectedConditions.elementToBeClickable(AcceptAll)).click();
					
					TimeUnit.SECONDS.sleep(1);

					
					try {
						utils.jsClick(driver, AcceptAll);
					}catch(Exception e) {
						utils.delaySeconds(2);
						wait.until(ExpectedConditions.elementToBeClickable(AcceptAll)).click();
						}
			  } catch (Exception e) {
				e.printStackTrace();
			}
				
			}
	
public void Click_on_the_menu_item() {
    try {
			
			//wait.until(ExpectedConditions.elementToBeClickable(homeMenuBtn)).click();
			
			TimeUnit.SECONDS.sleep(4);

			
			try {
				utils.jsClick(driver, homeMenuBtn);
			}catch(Exception e) {
				utils.delaySeconds(2);
				wait.until(ExpectedConditions.elementToBeClickable(homeMenuBtn)).click();
				}
	  } catch (Exception e) {
		e.printStackTrace();
	}
}	

public void Click_on_the_onboarding_page() {
	      try {
				
				//wait.until(ExpectedConditions.elementToBeClickable(OnboardingBtn)).click();
				
				TimeUnit.SECONDS.sleep(2);

				
				try {
					utils.jsClick(driver, OnboardingBtn);
				}catch(Exception e) {
					utils.delaySeconds(2);
					wait.until(ExpectedConditions.elementToBeClickable(OnboardingBtn)).click();
					}
		  } catch (Exception e) {
			e.printStackTrace();
		}
			
		
	}


	public void closeBrowser1() {
		try {
			utils.delaySeconds(5);

			wait.until(ExpectedConditions.elementToBeClickable(hmeLogo)).click();
			wait.until(ExpectedConditions.elementToBeClickable(hmeLogout)).click();
			utils.delaySeconds(3);

			driver.close();
		} catch (Exception e) {
			LOGGER.error(e);
			e.printStackTrace();
		}

	}

	public void LanuchApp() {
		try {
			switch (CommonVariable.ENVIRONMENT) {
			case "Stage":
				driver.get(CommonVariable.STAGEURL);				
				LOGGER.info("Successfully Launched "+ CommonVariable.ENVIRONMENT + CommonVariable.STAGEURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.STAGEURL);
				break;

			case "ProdEU":
				driver.get(CommonVariable.PRODEUURL);				
				LOGGER.info("Successfully Launched "+ CommonVariable.ENVIRONMENT + CommonVariable.PRODEUURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is "+CommonVariable.PRODEUURL);
				break;
			case "ProdUS":
				driver.get(CommonVariable.PRODUSURL);				
				LOGGER.info("Successfully Launched "+CommonVariable.ENVIRONMENT + CommonVariable.PRODUSURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is "+CommonVariable.PRODUSURL);
				break;
				
			case "ProdCN":
				driver.get(CommonVariable.PRODCNURL);				
				LOGGER.info("Successfully Launched "+ CommonVariable.ENVIRONMENT + CommonVariable.PRODCNURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is "+CommonVariable.PRODCNURL);
				break;
			case "Test":
				driver.get(CommonVariable.TESTURL);				
				LOGGER.info("Successfully Launched "+CommonVariable.ENVIRONMENT +CommonVariable.TESTURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the "+CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is "+CommonVariable.TESTURL);
				break;

			default:
				driver.get(CommonVariable.TESTURL);				
				LOGGER.info("Successfully Launched" + CommonVariable.ENVIRONMENT +CommonVariable.TESTURL);
				ExtentCucumberAdapter.addTestStepLog("LANDED IN DEFAULT URL");
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is "+CommonVariable.TESTURL);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void testingEnv() {
		try {
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

}
