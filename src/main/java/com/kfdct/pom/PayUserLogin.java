package com.kfdct.pom;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.kfdct.utils.common.CommonVariable;

/**
 * Pay-user session: same UI as {@link LoginPage} after a <strong>fresh</strong> login surface. After scenario 002
 * the browser is usually still authenticated, so we clear cookies/storage and reload before credentials.
 */
public class PayUserLogin extends LoginPage {

	private static final By[] LOGIN_EMAIL_LOCATORS = new By[] { By.id("email-input"),
			By.cssSelector("input#email-input"), By.cssSelector("input[type='email']"),
			By.xpath("//input[contains(@name,'email') or contains(@name,'username')]") };

	public PayUserLogin() throws IOException {
		super();
	}

	public void launch_kf_app_for_pay_user() {
		openFreshLoginSessionForPayUser();
	}

	/**
	 * Clears session, opens login URL for the configured environment, then waits for an email/username field.
	 */
	private void openFreshLoginSessionForPayUser() {
		driver.switchTo().defaultContent();
		try {
			driver.manage().deleteAllCookies();
		} catch (Exception ignored) {
			// ignore
		}
		try {
			((JavascriptExecutor) driver).executeScript(
					"try{window.localStorage.clear();}catch(e){} try{window.sessionStorage.clear();}catch(e){}");
		} catch (Exception ignored) {
			// ignore
		}
		driver.get(CommonVariable.TESTURL);
		LanuchApp();
		waitForLoginEmailFieldWithOptionalRefresh();
	}

	private void waitForLoginEmailFieldWithOptionalRefresh() {
		WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(40));
		try {
			shortWait.until(d -> findLoginEmailField(d) != null);
			return;
		} catch (org.openqa.selenium.TimeoutException e) {
			driver.navigate().refresh();
		}
		wait.until(d -> findLoginEmailField(d) != null);
	}

	/** Returns first usable login email/username input, or null. */
	private WebElement findLoginEmailField(org.openqa.selenium.WebDriver d) {
		for (By by : LOGIN_EMAIL_LOCATORS) {
			List<WebElement> found;
			try {
				found = d.findElements(by);
			} catch (Exception e) {
				continue;
			}
			for (WebElement el : found) {
				try {
					if (el.isDisplayed() && el.isEnabled() && el.getRect().getHeight() > 0) {
						return el;
					}
				} catch (StaleElementReferenceException ignored) {
					// next
				}
			}
		}
		return null;
	}

	/**
	 * If already on login (e.g. right after {@link #launch_kf_app_for_pay_user()}), skip. Otherwise open a fresh
	 * session again — covers tags that run this step alone or navigation between steps.
	 */
	private void ensurePayUserOnLoginScreen() {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(12)).until(dr -> findLoginEmailField(dr) != null);
			return;
		} catch (org.openqa.selenium.TimeoutException ignored) {
			// fall through
		}
		openFreshLoginSessionForPayUser();
	}

	private WebElement waitForLoginEmailInteractable() {
		return wait.until(dr -> {
			WebElement el = findLoginEmailField(dr);
			if (el == null) {
				return null;
			}
			try {
				return el.isDisplayed() && el.isEnabled() ? el : null;
			} catch (StaleElementReferenceException e) {
				return null;
			}
		});
	}

	public void provide_pay_user_username_and_password_to_login_page() {
		try {
			ensurePayUserOnLoginScreen();
			WebElement email = waitForLoginEmailInteractable();
			if (email == null) {
				Assert.fail("Pay login: no email/username field after opening login URL. Current URL: "
						+ driver.getCurrentUrl());
			}
			email.clear();
			email.sendKeys(CommonVariable.PAY_USERNAME);
			utils.jsClick(driver, submitBtn);
			ExtentCucumberAdapter.addTestStepLog(CommonVariable.PAY_USERNAME);

			TimeUnit.SECONDS.sleep(1);
			wait.until(ExpectedConditions.elementToBeClickable(passwordTxt)).sendKeys(CommonVariable.PAY_PASSWORD);

			try {
				utils.jsClick(driver, submitBtn);
			} catch (Exception e) {
				utils.delaySeconds(5);
				wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
			}

		} catch (AssertionError e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
	}

	public void click_on_Accept_All_for_pay_user() {
		click_on_Accept_All();
	}

	public void click_on_client_search_for_pay_user() {
		try {

			wait.until(ExpectedConditions.elementToBeClickable(clientsearch)).click();
			wait.until(ExpectedConditions.elementToBeClickable(clientsearch)).sendKeys("CLM Test Company 2");

			TimeUnit.SECONDS.sleep(1);

			try {
				utils.jsClick(driver, CLM2);
			} catch (Exception e) {
				utils.delaySeconds(5);
				wait.until(ExpectedConditions.elementToBeClickable(CLM2)).click();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void Click_on_the_menu_item_for_pay_user() {
		try {

			TimeUnit.SECONDS.sleep(4);

			try {
				utils.jsClick(driver, homeMenuBtn);
			} catch (Exception e) {
				utils.delaySeconds(2);
				wait.until(ExpectedConditions.elementToBeClickable(homeMenuBtn)).click();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void Click_on_the_onboarding_page_for_pay_user() {
		try {

			TimeUnit.SECONDS.sleep(2);

			try {
				utils.jsClick(driver, OnboardingBtn);
			} catch (Exception e) {
				utils.delaySeconds(2);
				wait.until(ExpectedConditions.elementToBeClickable(OnboardingBtn)).click();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void LanuchApp() {
		try {
			switch (CommonVariable.ENVIRONMENT) {
			case "Stage":
				driver.get(CommonVariable.STAGEURL);
				LOGGER.info("Successfully Launched " + CommonVariable.ENVIRONMENT + CommonVariable.STAGEURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.STAGEURL);
				break;

			case "ProdEU":
				driver.get(CommonVariable.PRODEUURL);
				LOGGER.info("Successfully Launched " + CommonVariable.ENVIRONMENT + CommonVariable.PRODEUURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is " + CommonVariable.PRODEUURL);
				break;
			case "ProdUS":
				driver.get(CommonVariable.PRODUSURL);
				LOGGER.info("Successfully Launched " + CommonVariable.ENVIRONMENT + CommonVariable.PRODUSURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is " + CommonVariable.PRODUSURL);
				break;

			case "ProdCN":
				driver.get(CommonVariable.PRODCNURL);
				LOGGER.info("Successfully Launched " + CommonVariable.ENVIRONMENT + CommonVariable.PRODCNURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is " + CommonVariable.PRODCNURL);
				break;
			case "Test":
				driver.get(CommonVariable.TESTURL);
				LOGGER.info("Successfully Launched " + CommonVariable.ENVIRONMENT + CommonVariable.TESTURL);
				ExtentCucumberAdapter.addTestStepLog("Verifying the Smoke Test in the " + CommonVariable.ENVIRONMENT);
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is " + CommonVariable.TESTURL);
				break;

			default:
				driver.get(CommonVariable.TESTURL);
				LOGGER.info("Successfully Launched" + CommonVariable.ENVIRONMENT + CommonVariable.TESTURL);
				ExtentCucumberAdapter.addTestStepLog("LANDED IN DEFAULT URL");
				ExtentCucumberAdapter.addTestStepLog("The URL of the Environment is " + CommonVariable.TESTURL);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
