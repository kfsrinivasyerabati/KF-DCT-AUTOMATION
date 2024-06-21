package com.kfdct.utils;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.kfdct.utils.Utilities;
import com.kfdct.webdriverManager.DriverManager;

public class Filters {
	// WebDriver driver = DriverManager.getDriver();
	
	protected static final Logger LOGGER = (Logger) LogManager.getLogger();
	WebDriver driver = DriverManager.getDriver();

	WebDriverWait wait = DriverManager.getWait();
	Utilities utils = new Utilities();
	List<String> selectedFilterElement_list = new ArrayList<String>();
	
	public Filters() {
		super();
		PageFactory.initElements(driver, this);
	}
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Compensation ']")
	@FindBy(xpath = "//*[text()= ' Compensation ']")
	WebElement filterCompensation;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Employee Count ']")
	@FindBy(xpath = "//*[text()= ' Employee Count ']")
	WebElement filterEmployeeCount;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Industry ']")
	@FindBy(xpath = "//*[text()= ' Industry ']")
	WebElement filterIndustry;

	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()=' Family ']")
	@FindBy(xpath = "//*[text()=' Family ']")
	WebElement filterFamily;
	
	By container = By.xpath( "//*[@class ='items open']/kf-dropdown-item/div");
	//By container = By.xpath( "//*[@class='items-container']/div[@class ='items open']/kf-dropdown-item");
	//By container = By.xpath( "//*[@class='items-container']/div[@class ='items open']//kf-checkbox");
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Region ']")
	@FindBy(xpath = "//*[text()= ' Region ']")
	WebElement filterRegion;

	@FindBy(xpath = "(//*[@class='items-container'])[11]")
	WebElement containerRegion;

	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Revenue Range ']")
	@FindBy(xpath = "//*[text()= ' Revenue Range ']")
	WebElement filterRevenue;

	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Ownership Type ']")
	@FindBy(xpath = "//*[text()= ' Ownership Type ']")
	WebElement filterOwnershipType;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Reward Benchmark Approach ']")
	@FindBy(xpath = "//*[text()= ' Reward Benchmark Approach ']")
	WebElement filterRewardBenchmarkApproach;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Functional Area ']")
	@FindBy(xpath = "//*[text()= ' Functional Area ']")
	WebElement	filterFunArea;
	
	@FindBy(xpath="//button[@class='apply']")
	WebElement clickApply;
	
	@FindBy(xpath = "//*[text()='Filters']")
	WebElement clickFilter;
	
	
	@FindBy(xpath="//*[text()= 'Select a Custom Grade']")
	WebElement selectGrade;

	@FindBy(xpath="//*[@class='filters-container ng-star-inserted']/div[2]/kf-dropdown")
	WebElement chooseCustomVariable;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Grade Group ']")
	@FindBy(xpath = "//*[text()= ' Grade Group ']")
	WebElement filterGradeGroup;

	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()= ' Grade ']")
	@FindBy(xpath = "//*[text()= ' Grade ']")
	WebElement filterGrade;
	
	@FindBy(xpath="//button[@class='clear-all-icon ng-star-inserted']/kf-icon")
	WebElement filterClear;
	
	@FindBy(xpath="(//button[@class='clear-all-icon ng-star-inserted']/kf-icon)")
	WebElement clearFilter;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()=' Function ']")
	@FindBy(xpath = "//*[text()=' Function ']")
	WebElement filterFunction;
	
	@FindBy(xpath="//*[@class='blocking-loader']//img")
	WebElement pageLoadSpinner;
	
	//@FindBy(xpath = "//*[@class='ui-tabview-panels']/p-tabpanel[1]/div/div //*[text()=' Subfunction ']")
	@FindBy(xpath = "//*[text()=' Subfunction ']")
	WebElement filterSubFunction;
	          

	public List<String> applyFilter_toReport(WebDriver driver, int count, WebElement clickFilter, WebElement filterItem,
			By container, WebElement clickApply) {
		Actions actions = new Actions(driver);
		try {
			//utils.delaySeconds(5);
			wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			selectedFilterElement_list.clear();
			try {
			wait.until(ExpectedConditions.visibilityOf(clickFilter)).isDisplayed();
			} catch (Exception e) {
				utils.delaySeconds(10);
				wait.until(ExpectedConditions.elementToBeClickable(clickFilter)).click();
				//wait.until(ExpectedConditions.elementToBeClickable(clickFilterCAP)).click();
			}
			try {
				wait.until(ExpectedConditions.elementToBeClickable(clickFilter)).click();
			} catch (Exception e) {
				utils.delaySeconds(10);
				wait.until(ExpectedConditions.elementToBeClickable(clickFilter)).click();
//				wait.until(ExpectedConditions.elementToBeClickable(clickFilterCAP)).click();
			}
			try {
				wait.until(ExpectedConditions.elementToBeClickable(filterItem)).click();
			} catch (Exception e) {
				utils.delaySeconds(10);
				wait.until(ExpectedConditions.elementToBeClickable(filterItem)).click();
			}

			List<WebElement> container_elements = driver.findElements(container);
			if(container_elements.size() <= count) {
				count = container_elements.size()-1;
			}
			selectedFilterElement_list = utils.randomFilterSelection(container_elements, count, container, driver,filterItem);
			System.out.println(selectedFilterElement_list);
			utils.delaySeconds(3);
			utils.jsScroll(driver,0,-300);
			try {
				utils.jsClick(driver, clickApply);
			} catch (Exception e) {
				utils.delaySeconds(10);
				wait.until(ExpectedConditions.elementToBeClickable(
						By.xpath("//*[*[*[*[@role='tablist']]]]/following-sibling::button/span/span"))).click();
			}

//			try {
//				
//				actions.moveToElement(clickApply).click().perform();
//		}catch(Exception e) {
//			actions.moveToElement(clickApply).click().perform();
//			}

			utils.delaySeconds(10);
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		return selectedFilterElement_list;

	}

	/*
	 * public void click_on_apply_button(WebElement clickApply,WebDriver driver) {
	 * Actions actions = new Actions(driver); try {
	 * wait.until(ExpectedConditions.elementToBeClickable(clickApply)).click();
	 * actions.moveToElement(clickApply).click().perform(); } catch (Exception e) {
	 * e.printStackTrace(); Assert.fail(e.getMessage()); }
	 * 
	 * }
	 */
	
	
	public void selectReruiredFilterOptions(String filterName, int count) {
		try {	
			
			if(filterName.equalsIgnoreCase("Compensation")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterCompensation,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Compensation : "+selectedFilterElement_list);
			}			
		
			else if(filterName.equalsIgnoreCase("Employee Count"))  {
				utils.delaySeconds(3);
			selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
					filterEmployeeCount,container,clickApply);
			ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Employee Count : "+selectedFilterElement_list);
			}
			else if(filterName.equalsIgnoreCase("Industry")) {
				utils.delaySeconds(3);
			selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
					filterIndustry,container,clickApply);
			ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Industry : "+selectedFilterElement_list);
			
			}
			else if(filterName.equalsIgnoreCase("Family")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterFamily,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Family : "+selectedFilterElement_list);
			}			
		
			else if(filterName.equalsIgnoreCase("Region"))  {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterRegion,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Region : "+selectedFilterElement_list);
			}
			else if(filterName.equalsIgnoreCase("Revenue Range")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterRevenue,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Revenue Range : "+selectedFilterElement_list);
			}
			else if(filterName.equalsIgnoreCase("Grade Group")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterGradeGroup,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Grade Group : "+selectedFilterElement_list);
			}
			else if(filterName.equalsIgnoreCase("Grade")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterGrade,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Grade : "+selectedFilterElement_list);
			}
			else if(filterName.equalsIgnoreCase("Functional Area")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterFunArea,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Functional Area : "+selectedFilterElement_list);
			}
			
			else if(filterName.equalsIgnoreCase("Function")) {
				utils.delaySeconds(3);
				try {
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterFunction,container,clickApply);
				}catch(Exception e) {
					wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
					selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
							filterFunction,container,clickApply);
				}
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Function : "+selectedFilterElement_list);
			}			
			
			else if(filterName.equalsIgnoreCase("Subfunction")) {
				utils.delaySeconds(3);
				selectedFilterElement_list= applyFilter_toReport(driver,count,clickFilter,
						filterSubFunction,container,clickApply);
				ExtentCucumberAdapter.addTestStepLog("Following Filter Items are selected in Sub Function : "+selectedFilterElement_list);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}

	}
	
	public void selectAllData(String organization) {
		try {	
			selectedFilterElement_list.clear();
			wait.until(ExpectedConditions.elementToBeClickable(clickFilter)).click();
			wait.until(ExpectedConditions.elementToBeClickable(filterOwnershipType)).click();
			driver.findElement(By.xpath("//*[@class='items open']/div")).click();			
			ExtentCucumberAdapter.addTestStepLog("Select All is choose from Organization Filter");
			//actions.moveToElement(clickApply).click().perform();
			utils.delaySeconds(10);

		} catch (Exception e) {
			//e.printStackTrace();
			//Assert.fail(e.getMessage());
			ExtentCucumberAdapter.addTestStepLog("No Organization found in the filter option");

		}

	}
	
	public void select_a_custom_grade() {
		try {
			utils.delaySeconds(10);
			try {
			wait.until(ExpectedConditions.elementToBeClickable(chooseCustomVariable)).click();
			} catch (Exception e) {
				utils.delaySeconds(30);
				wait.until(ExpectedConditions.elementToBeClickable(chooseCustomVariable)).click();
			}
			try {
			utils.jsClick(driver, selectGrade);
		} catch (Exception e) {
			utils.delaySeconds(6);
			utils.jsClick(driver, selectGrade);
		}

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());

		}
		
	}
	
	public void clear_all_filters() {
		
		try {	
			List<WebElement>closeButton=driver.findElements(By.xpath("//button[@class='clear-all-icon ng-star-inserted']/kf-icon"));
			try {
				utils.jsClick(driver,clickFilter);
			}catch(Exception e) {
				utils.delaySeconds(15);
				wait.until(ExpectedConditions.elementToBeClickable(clickFilter)).click();
			}
			
			for(int i=1; i<=closeButton.size();i++) {
				//
				System.out.println("//button[@class='clear-all-icon ng-star-inserted']/kf-icon)["+i+"]");
				//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='clear-all-icon ng-star-inserted']/kf-icon)"))).click();
				utils.jsClick(driver,clearFilter);
				utils.delaySeconds(5);
			}
			try {
				wait.until(ExpectedConditions.elementToBeClickable(clickApply)).click();
			}catch(Exception e) {
				utils.delaySeconds(20);
				wait.until(ExpectedConditions.elementToBeClickable(clickApply)).click();
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
	}
	
	public void clickFilterExternally(WebElement filterItem) {
		try{
			try {
		
			wait.until(ExpectedConditions.elementToBeClickable(filterItem)).click();
		} catch (Exception e) {
			utils.delaySeconds(10);
			wait.until(ExpectedConditions.elementToBeClickable(filterItem)).click();
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	

}
