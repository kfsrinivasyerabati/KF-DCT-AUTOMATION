package com.kfdct.webdriverManager;

import java.io.File;
import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

import com.kfdct.utils.common.CommonVariable;
import com.kfdct.utils.common.VariableManager;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {
	private static WebDriver driver = null;
	protected static final Logger LOGGER = (Logger) LogManager.getLogger();
	public static WebDriverWait wait;

	public static ThreadLocal<WebDriver> webDriver = new ThreadLocal<WebDriver>();
	VariableManager variableManager = new VariableManager();
//	Email email = new Email();
	
	@BeforeMethod
	public void CreateDriver() {
		if (DriverManager.getDriver() == null) {
			try {
				variableManager.loadProperties();
				DriverManager.launchBrowser();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	}
	
	public static void launchBrowser() {
		try {
	switch (CommonVariable.BROWSER) {
			case "chrome":
				/***Selenium webdriver handles chrome driver setup so command the WebDriverManager setup***/
				//WebDriverManager.chromedriver().setup();					
				// Setting new download directory path
				Map<String, Object> prefs = new HashMap<String, Object>();
				// Use File.separator as it will work on any OS
				prefs.put("download.default_directory", System.getProperty("user.dir") + File.separator
						+ "externalFiles" + File.separator + "downloadFiles");
				// Adding cpabilities to ChromeOptions
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--remote-allow-origins=*");
				options.setExperimentalOption("prefs", prefs);
				// Launching the browser
//				driver=new ChromeDriver(options);
				
				// To Turns off multiple download warning
				prefs.put("profile.default_content_settings.popups", 0);
				//prefs.put("profile.content_settings.pattern_pairs.*.multiple-automatic-downloads", 1);
				prefs.put("profile.default_content_setting_values.automatic_downloads", 1);
				// Turns off download prompt
				prefs.put("download.prompt_for_download", false);
				// 1 = allow site notifications without the Chrome "Allow / Block" prompt for typical builds
				prefs.put("profile.default_content_setting_values.notifications", Integer.valueOf(1));
				// options.setPageLoadStrategy(PageLoadStrategy.EAGER);
				// Launching browser with desired capabilities
				driver = new ChromeDriver(options);
				grantChromeNotificationPermissionsForConfiguredUrls();

				LOGGER.info("chrome launched successfully");
				break;

			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				LOGGER.info("firefox launched successfully");
				break;
			case "edge":
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				LOGGER.info("edge launched successfully");
				break;

			default:
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				grantChromeNotificationPermissionsForConfiguredUrls();
				LOGGER.info("chrome launched successfully");
				break;
			}
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			// new WebDriverWait(driver, Duration.ofSeconds(20));
			wait = new WebDriverWait(driver, Duration.ofSeconds(160));

		} catch (Exception e) {

		}
	}

	/**
	 * Grants the Notifications permission via Chrome DevTools so the OS/Chrome prompt does not block
	 * automation after pages like the leaderboard. Uses {@link CommonVariable} login URLs.
	 */
	private static void grantChromeNotificationPermissionsForConfiguredUrls() {
		if (!(driver instanceof ChromeDriver)) {
			return;
		}
		ChromeDriver chrome = (ChromeDriver) driver;
		String[] candidates = new String[] { CommonVariable.TESTURL, CommonVariable.STAGEURL,
				CommonVariable.PRODEUURL, CommonVariable.PRODUSURL, CommonVariable.PRODCNURL };
		for (String raw : candidates) {
			if (raw == null) {
				continue;
			}
			String url = raw.trim();
			if (url.isEmpty() || url.startsWith("//")) {
				continue;
			}
			try {
				String normalized = url.split("\\?")[0];
				if (!normalized.toLowerCase().startsWith("http")) {
					continue;
				}
				URI uri = URI.create(normalized);
				String host = uri.getHost();
				if (host == null || host.isEmpty()) {
					continue;
				}
				int port = uri.getPort();
				String origin = uri.getScheme() + "://" + host + (port > 0 ? (":" + port) : "");
				Map<String, Object> params = new HashMap<>();
				params.put("origin", origin);
				params.put("permissions", Collections.singletonList("notifications"));
				chrome.executeCdpCommand("Browser.grantPermissions", params);
			} catch (Exception e) {
				LOGGER.warn("Could not grant notification permission for URL: " + url, e);
			}
		}
	}

	public static WebDriverWait getWait() {
		return wait;
	}

	public static void setWait(WebDriverWait wait) {
		DriverManager.wait = wait;
	}

	public static WebDriver getDriver() {
		return driver;
	}
			


	/*@After
	public void addScreenshot(Scenario scenario){	
		
		if(scenario.isFailed()) {
	      final byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
	      scenario.attach(screenshot, "image/png", "image");
		}
	}*/

}