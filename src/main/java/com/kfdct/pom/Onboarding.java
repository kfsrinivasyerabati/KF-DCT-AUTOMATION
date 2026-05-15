package com.kfdct.pom;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.kfdct.utils.Utilities;
import com.kfdct.webdriverManager.DriverManager;

public class Onboarding {
	WebDriver driver = DriverManager.getDriver();
	
	//protected static final Logger LOGGER = (Logger) LogManager.getLogger();

	public Onboarding() throws IOException {
		
		PageFactory.initElements(driver, this);}

	WebDriverWait wait = DriverManager.getWait();
	Utilities utils = new Utilities();

   //@FindBy(xpath = "//*[@id='id_icon_button'] ")
	@FindBy(xpath="//*[contains(text(),'Add Subsidiary')]")
	WebElement AddSubsidiary;

    @FindBy(xpath = "//*[@id='5001-input']")
	WebElement Subsidiaryorgname;
    
    @FindBy(xpath = "//*[@id='5026_button']/div")
	WebElement Currency;
    
    @FindBy(xpath = "//*[@id='5061_button']/div")
	WebElement Industry;
    @FindBy(xpath = "//*[@id='5061-options']/ul/li[1]")
    
	WebElement Industrydropdown;
    @FindBy(xpath ="//*[@id='5062_button']/div")
    WebElement Sector;
    
    @FindBy(xpath = "//*[@id='5081_button']/div")
	WebElement Industrysegment;
    
    @FindBy(xpath = "//*[@id='5046_button']/div")
	WebElement SubsidiaryGovernance;
    
    @FindBy(xpath = "//*[@id='5021-input']")
	WebElement TotalGlobalRevenue;
    
    @FindBy(xpath = "//*[@id='5041-input']")
	WebElement TotalGlobalEmployees;
    
    @FindBy(xpath = "//*[@id='5121_button']/div")
	WebElement Businessscope;
    
    @FindBy(xpath = "//*[@id='5121-options']/ul/li[2]")
	WebElement PLmanufact;
    
    @FindBy(xpath = "//*[@id='5111_button']/div")
    WebElement RevenuefromIO;
    
    @FindBy(xpath = "//*[contains(text(),'Continue')]")
    WebElement Continue;
    
    @FindBy(xpath = "//*[@id='30001_button']/div")
    WebElement Country;
    
    @FindBy(xpath = "//*[@id='30001_button']/div")
    WebElement Country2;
    
    @FindBy(xpath = "//*[@id='30002_button']/div/span")
    WebElement Maporg;
    
    @FindBy(xpath = "//*[@id='30002-options']/ul/li[1]")
    WebElement NoMatch;
    
    @FindBy(xpath = "//*[@id='30003-input']")
    WebElement Revenue;
    
    @FindBy(xpath = "//*[@id='30005-input']")
    WebElement Headcount;
    
    @FindBy(xpath = "//*[@id='id_button']/span")
    WebElement Addanothercountry;
    
  
  //*[contains(text(),'Add Another Country')]
    
    @FindBy(xpath = "//*[@id='id_icon_button']/span")
    WebElement ContinueReview;
    
    @FindBy(xpath = "//*[contains(text(),'Finish Review')]")
    WebElement FinishReview;
    
    @FindBy(xpath = "//*[@id='leaderboard_link']")
    WebElement Leaderboard;

	/** Profile / header menu (opens before Sign out). Adjust xpath in this class if the UI changes. */
	@FindBy(xpath = "//*[@id='chevron-down-icon']")
	WebElement headerMenuDropdown;

	/** Sign out control (after menu is open). Adjust xpath in this class if the UI changes. */
	@FindBy(xpath = "//*[@id='nav-profile-signout']/span")
	WebElement signOut;

	/** Full-page overlay that blocks clicks after navigation (e.g. after leaderboard). */
	private static final By BLOCKING_LOADER = By.cssSelector("div.blocking-loader");
	private static final By HEADER_MENU_CHEVRON = By.xpath("//*[@id='chevron-down-icon']");
	/** Parent anchor for sign-out; use for "menu open?" checks (child span can be zero-sized). */
	private static final By PROFILE_SIGN_OUT = By.xpath("//*[@id='nav-profile-signout']");

    public void Click_on_the_Add_Subsidiary() {
        try {
        	TimeUnit.SECONDS.sleep(10);
        	System.out.println("click on subsidary");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(5);
        	((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        
    			wait.until(ExpectedConditions.elementToBeClickable(AddSubsidiary)).click();
    			
    			TimeUnit.SECONDS.sleep(2);

    			
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
    	
    }
	public void Provide_Subsidiary_Name() {
	      try {
				
				wait.until(ExpectedConditions.elementToBeClickable(Subsidiaryorgname)).click();
				wait.until(ExpectedConditions.elementToBeClickable(Subsidiaryorgname)).sendKeys("Sub test 01052026V");
				
				TimeUnit.SECONDS.sleep(2);

				
		  } catch (Exception e) {
			e.printStackTrace();
		}
		}
	public void Add_Total_Global_Employees() {
	      try {
				
				wait.until(ExpectedConditions.elementToBeClickable(TotalGlobalEmployees)).click();
				wait.until(ExpectedConditions.elementToBeClickable(TotalGlobalEmployees)).sendKeys("10000");
				
				TimeUnit.SECONDS.sleep(2);

				
		  } catch (Exception e) {
			e.printStackTrace();
		}
		}
	
	public void Select_Industry() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedindustryType = driver.findElement(By.xpath("//*[@id='5061_button']/div")); // Assuming button shows selected
			String selectedIndustryValue = selectedindustryType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(Industry)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Industrydropdown)).click();


			System.out.println("Currently selected Industry: " + selectedIndustryValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> industryTypeList = driver.findElements(By.xpath("//*[@id='5061-options']/ul"));

			// Filter out the selected group from the list
			List<WebElement> differentindustryType = industryTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedIndustryValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentindustryType.size() > 0) {
			    Random rand = new Random();
			    WebElement randomindustryType = differentindustryType.get(rand.nextInt(differentindustryType.size()));
			    System.out.println("Select industry type: " + randomindustryType.getText());
			    randomindustryType.click();
			    }
			else {
				System.out.println("No Multiple industry");
				for (WebElement industry : industryTypeList) {
			        if (industry.getText().trim().equalsIgnoreCase(selectedIndustryValue)) {
			            industry.click();
			            System.out.println("Clicked on the same industry type again: " + selectedIndustryValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select Industry dropdown");
				e.printStackTrace();
			}
		}
	
	public void Select_Sector() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedsectorType = driver.findElement(By.xpath("//*[@id='5062_button']/div")); // Assuming button shows selected
			String selectedSectorValue = selectedsectorType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(Sector)).click();


			System.out.println("Currently selected Sector: " + selectedSectorValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> sectorTypeList = driver.findElements(By.xpath("//*[@id='5062-options']"));

			// Filter out the selected group from the list
			List<WebElement> differentsectorType = sectorTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedSectorValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentsectorType.size() > 0) {
			    Random rand = new Random();
			    WebElement randomsectorType = differentsectorType.get(rand.nextInt(differentsectorType.size()));
			    System.out.println("Select sector type: " + randomsectorType.getText());
			    randomsectorType.click();
			    }
			else {
				System.out.println("No Multiple industry");
				for (WebElement sector : sectorTypeList) {
			        if (sector.getText().trim().equalsIgnoreCase(selectedSectorValue)) {
			            sector.click();
			            System.out.println("Clicked on the same sector type again: " + selectedSectorValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select sector dropdown");
				e.printStackTrace();
			}
		}
	public void Select_Segment() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedsegmentType = driver.findElement(By.xpath("//*[@id='5081_button']/div")); // Assuming button shows selected
			String selectedSegmentValue = selectedsegmentType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(Industrysegment)).click();


			System.out.println("Currently selected segment: " + selectedSegmentValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> segmentTypeList = driver.findElements(By.xpath("//*[@id='5081-options']"));

			// Filter out the selected group from the list
			List<WebElement> differentsegmentType = segmentTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedSegmentValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentsegmentType.size() > 0) {
			    Random rand = new Random();
			    WebElement randomsegmentType = differentsegmentType.get(rand.nextInt(differentsegmentType.size()));
			    System.out.println("Select segment type: " + randomsegmentType.getText());
			    randomsegmentType.click();
			    }
			else {
				System.out.println("No Multiple segment");
				for (WebElement segment : segmentTypeList) {
			        if (segment.getText().trim().equalsIgnoreCase(selectedSegmentValue)) {
			            segment.click();
			            System.out.println("Clicked on the same segment type again: " + selectedSegmentValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select Segment dropdown");
				e.printStackTrace();
			}
		}
	 // General infor continue 
		public void Click_on_Continueb() {
	        try {
	        	TimeUnit.SECONDS.sleep(5);
	        	System.out.println("click on Continueb");
	        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
	        	TimeUnit.SECONDS.sleep(5);
	      
	        
	    			wait.until(ExpectedConditions.elementToBeClickable(Continue)).click();
	    			
	    			TimeUnit.SECONDS.sleep(2);

	    			
	    			} 
	        catch (Exception e) {
	    		e.printStackTrace();}
	}
		
		
		public void Add_Total_Global_Revenue() {
		    try {
					
					wait.until(ExpectedConditions.elementToBeClickable(TotalGlobalRevenue)).click();
					wait.until(ExpectedConditions.elementToBeClickable(TotalGlobalRevenue)).sendKeys("1000000");
					
					TimeUnit.SECONDS.sleep(2);

					
			  } catch (Exception e) {
				e.printStackTrace();
			}
			}
	
	public void Select_Revenue_from_International_operations() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedRIOType = driver.findElement(By.xpath("//*[@id='5121_button']/div")); // Assuming button shows selected
			String selectedRIOValue = selectedRIOType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(RevenuefromIO)).click();


			System.out.println("Currently selected RIO: " + selectedRIOValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> RIOTypeList = driver.findElements(By.xpath("//*[@id='5111-options']/ul/li[2]"));

			// Filter out the selected group from the list
			List<WebElement> differentRIOType = RIOTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedRIOValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentRIOType.size() > 0) {
			    Random rand = new Random();
			    WebElement randomRIOType = differentRIOType.get(rand.nextInt(differentRIOType.size()));
			    System.out.println("Select RevenuefromInternational type: " + randomRIOType.getText());
			    randomRIOType.click();
			    }
			else {
				System.out.println("No Multiple Revenue from International Operations");
				for (WebElement RIO : RIOTypeList) {
			        if (RIO.getText().trim().equalsIgnoreCase(selectedRIOValue)) {
			            RIO.click();
			            System.out.println("Clicked on the same Revenue from International Operations type again: " + selectedRIOValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select Revenue from International Operations dropdown");
				e.printStackTrace();
			}
		}
	
	

	public void Select_Business_scope() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedBscopeType = driver.findElement(By.xpath("//*[@id='5121_button']/div")); // Assuming button shows selected
			String selectedBscopeValue = selectedBscopeType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(Businessscope)).click();


			System.out.println("Currently selected bscope: " + selectedBscopeValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> scopeTypeList = driver.findElements(By.xpath("//*[@id='5121-options']"));

			// Filter out the selected group from the list
			List<WebElement> differentscopeType = scopeTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedBscopeValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentscopeType.size() > 0) {
			    Random rand = new Random();
			    WebElement randombscopeType = differentscopeType.get(rand.nextInt(differentscopeType.size()));
			    System.out.println("Select bscope type: " + randombscopeType.getText());
			    randombscopeType.click();
			    }
			else {
				System.out.println("No Multiple business scope");
				for (WebElement scope : scopeTypeList) {
			        if (scope.getText().trim().equalsIgnoreCase(selectedBscopeValue)) {
			            scope.click();
			            System.out.println("Clicked on the same Bscope type again: " + selectedBscopeValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select bscope dropdown");
				e.printStackTrace();
			}
		}
	

	public void Click_on_Country() {
		try {
			TimeUnit.SECONDS.sleep(2);
			Thread.sleep(200);
			//List <WebElement> grouplist = driver.findElements(By.xpath("//*[@id='all_groups_list-options']//ul//li"));
			WebElement selectedcountryType = driver.findElement(By.xpath("//*[@id='30001_button']/div")); // Assuming button shows selected
			String selectedcountryValue = selectedcountryType.getText().trim();
			wait.until(ExpectedConditions.elementToBeClickable(Country)).click();


			System.out.println("Currently selected Country: " + selectedcountryValue);
			//shortWait.until(ExpectedConditions.elementToBeClickable(all_groups_dropdown)).click();
			// Get all group list options
			List<WebElement> countryTypeList = driver.findElements(By.xpath("//*[@id='30001-options']/ul"));

			// Filter out the selected group from the list
			List<WebElement> differentcountryType = countryTypeList.stream()
			        .filter(group -> !group.getText().trim().equalsIgnoreCase(selectedcountryValue))
			        .collect(Collectors.toList());

			// Choose randomly from the unselected options
			if (differentcountryType.size() > 0) {
			    Random rand = new Random();
			    WebElement randomcountryType = differentcountryType.get(rand.nextInt(differentcountryType.size()));
			    System.out.println("Select Country type: " + randomcountryType.getText());
			    randomcountryType.click();
			    }
			else {
				System.out.println("No Multiple Countries");
				for (WebElement country : countryTypeList) {
			        if (country.getText().trim().equalsIgnoreCase(selectedcountryValue)) {
			            country.click();
			            System.out.println("Clicked on the same Country type again: " + selectedcountryValue);
			            break;
			        }}
			}
			}catch (Exception e) {
				Assert.fail("Unable to select Countries dropdown");
				e.printStackTrace();
			}
		}


	public void Select_Map_Organization() {
        try {
        	TimeUnit.SECONDS.sleep(2);
        	System.out.println("Select Map my Organization");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(3);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(Maporg)).click();
    			
    			TimeUnit.SECONDS.sleep(2);

    			
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}
	public void Select_No_Match() {
        try {
        	TimeUnit.SECONDS.sleep(3);
        	System.out.println("Select No Match");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(2);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(NoMatch)).click();
    			
    			TimeUnit.SECONDS.sleep(3);

    			
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}

	public void Provide_Revenue() {
	      try {
				
				wait.until(ExpectedConditions.elementToBeClickable(Revenue)).click();
				wait.until(ExpectedConditions.elementToBeClickable(Revenue)).sendKeys("202600");
				
				TimeUnit.SECONDS.sleep(2);

				
		  } catch (Exception e) {
			e.printStackTrace();
		}
		}
	
	public void Provide_Headcount() {
	      try {
				
				wait.until(ExpectedConditions.elementToBeClickable(Headcount)).click();
				wait.until(ExpectedConditions.elementToBeClickable(Headcount)).sendKeys("600");
				
				TimeUnit.SECONDS.sleep(2);

				
		  } catch (Exception e) {
			e.printStackTrace();
		}
		}
	

	
	public void Click_on_Continuec() {
        try {
        	TimeUnit.SECONDS.sleep(5);
        	System.out.println("click on Continue after adding country");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(5);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(Continue)).click();
    			
    			TimeUnit.SECONDS.sleep(2);

    			
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}

	public void Click_on_Continue_to_Review() {
        try {
        	TimeUnit.SECONDS.sleep(5);
        	System.out.println("click on Continue to Review");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(5);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(ContinueReview)).click();
    			
    			TimeUnit.SECONDS.sleep(2);

    			
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}


	public void Click_on_Finish_Review() {
        try {
        	TimeUnit.SECONDS.sleep(5);
        	System.out.println("click on FinishReview");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(5);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(FinishReview)).click();
    			
    			TimeUnit.SECONDS.sleep(2);

    			TimeUnit.SECONDS.sleep(5);
            	((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}
	
	public void Click_on_Leaderboard() {
        try {
        	TimeUnit.SECONDS.sleep(5);
        	System.out.println("click on Leaderboard");
        	//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddSubsidiary);
        	TimeUnit.SECONDS.sleep(5);
      
        
    			wait.until(ExpectedConditions.elementToBeClickable(Leaderboard)).click();
    			
    			TimeUnit.SECONDS.sleep(2);
    			waitUntilBlockingLoaderInvisible();
    			dismissNotificationOrGoogleAllowPromptIfPresent();

    			} 
        catch (Exception e) {
    		e.printStackTrace();}
}

	/**
	 * Clicks an in-page "Allow" on notification / consent prompts (e.g. after leaderboard). Safe no-op if absent.
	 */
	private void dismissNotificationOrGoogleAllowPromptIfPresent() {
		By[] allowLocators = new By[] {
				By.xpath("//button[normalize-space()='Allow']"),
				By.xpath("//button[contains(., 'Allow') and contains(., 'otif')]"),
				By.xpath("//*[@role='dialog' or @role='alertdialog']//button[contains(.,'Allow')]"),
				By.xpath("//*[contains(@class,'notification')]//button[contains(.,'Allow')]") };
		for (By by : allowLocators) {
			try {
				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
				WebElement el = shortWait.until(ExpectedConditions.elementToBeClickable(by));
				if (el.isDisplayed()) {
					utils.jsClick(driver, el);
					TimeUnit.SECONDS.sleep(1);
					return;
				}
			} catch (Exception ignored) {
				// try next locator
			}
		}
	}

	/**
	 * Opens profile menu. Tries the clickable parent of the chevron, JS click, and Actions; waits until Sign out
	 * is actually clickable (panel open).
	 */
	public void Click_on_Menu_Dropdown() {
		try {
			driver.switchTo().defaultContent();
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

			By[] menuTriggers = new By[] { By.xpath("//*[@id='chevron-down-icon']/ancestor::button[1]"),
					By.xpath("//*[@id='chevron-down-icon']/ancestor::a[1]"), HEADER_MENU_CHEVRON,
					By.xpath("//*[@id='chevron-down-icon']/parent::*") };

			for (int attempt = 0; attempt < 25; attempt++) {
				tryWaitUntilBlockingLoaderInvisible(35);

				for (By triggerBy : menuTriggers) {
					List<WebElement> nodes = driver.findElements(triggerBy);
					for (WebElement raw : nodes) {
						WebElement menu = raw;
						try {
							if (!menu.isDisplayed()) {
								continue;
							}
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
									menu);
							TimeUnit.MILLISECONDS.sleep(300);
							try {
								new WebDriverWait(driver, Duration.ofSeconds(8))
										.until(ExpectedConditions.elementToBeClickable(menu));
								menu.click();
							} catch (org.openqa.selenium.StaleElementReferenceException stale) {
								continue;
							} catch (Exception clickErr) {
								try {
									utils.jsClick(driver, menu);
								} catch (Exception jsErr) {
									new Actions(driver).moveToElement(menu).pause(Duration.ofMillis(150)).click()
											.perform();
								}
							}
							TimeUnit.MILLISECONDS.sleep(500);
							if (profileMenuDropdownOpen(15)) {
								return;
							}
						} catch (org.openqa.selenium.StaleElementReferenceException e) {
							continue;
						} catch (Exception ignored) {
							// try next candidate
						}
					}
				}

				try {
					WebDriverWait shortPresence = new WebDriverWait(driver, Duration.ofSeconds(10));
					WebElement chev = shortPresence
							.until(ExpectedConditions.presenceOfElementLocated(HEADER_MENU_CHEVRON));
					new Actions(driver).moveToElement(chev).pause(Duration.ofMillis(200)).click().perform();
					TimeUnit.MILLISECONDS.sleep(500);
					if (profileMenuDropdownOpen(15)) {
						return;
					}
				} catch (Exception ignored) {
					// next attempt
				}

				TimeUnit.MILLISECONDS.sleep(600);
			}
			Assert.fail("Unable to open menu dropdown after retries (Sign out did not become clickable).");
		} catch (AssertionError e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Unable to open menu dropdown: " + e.getMessage());
		}
	}

	/** True while any {@code div.blocking-loader} is still displayed (handles multiple / stale nodes). */
	private boolean isAnyBlockingLoaderVisible(WebDriver d) {
		for (WebElement el : d.findElements(BLOCKING_LOADER)) {
			try {
				if (el.isDisplayed()) {
					return true;
				}
			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				// next poll will re-find
			}
		}
		return false;
	}

	/** Waits until no blocking loader is visible (uses the same timeout as {@link DriverManager#getWait()}). */
	private void waitUntilBlockingLoaderInvisible() {
		wait.until(d -> !isAnyBlockingLoaderVisible(d));
	}

	/**
	 * Best-effort loader wait for header actions: avoids tying menu open to the full 160s global wait when a
	 * loader node stays in the DOM.
	 */
	private void tryWaitUntilBlockingLoaderInvisible(int maxSeconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(maxSeconds)).until(d -> !isAnyBlockingLoaderVisible(d));
		} catch (org.openqa.selenium.TimeoutException e) {
			System.out.println(
					"Onboarding: blocking-loader still visible after " + maxSeconds + "s; attempting header menu.");
		}
	}

	private boolean profileMenuDropdownOpen(int waitSeconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(waitSeconds))
					.until(ExpectedConditions.elementToBeClickable(PROFILE_SIGN_OUT));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/** Clicks Sign out (opens profile menu first if {@link #headerMenuDropdown} is used in the feature). */
	public void Click_Sign_Out() {
		try {
			waitUntilBlockingLoaderInvisible();
			TimeUnit.SECONDS.sleep(1);
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
			WebElement out = wait.until(ExpectedConditions.elementToBeClickable(PROFILE_SIGN_OUT));
			try {
				utils.jsClick(driver, out);
			} catch (Exception e) {
				out.click();
			}
			TimeUnit.SECONDS.sleep(2);
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Unable to click sign out: " + e.getMessage());
		}
	}
}
