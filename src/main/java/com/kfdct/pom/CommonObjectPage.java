package com.kfdct.pom;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.kfdct.utils.ExcelReader;
import com.kfdct.utils.Filters;
import com.kfdct.utils.Utilities;
import com.kfdct.webdriverManager.DriverManager;

public class CommonObjectPage {
	
	
	WebDriver driver = DriverManager.getDriver();
	protected static final Logger LOGGER = (Logger) LogManager.getLogger();
	static boolean flag = true;
	Actions actions = new Actions(driver);
	WebDriverWait wait = DriverManager.getWait();
	Utilities utils = new Utilities();
	String landingPage_txt;
	Filters filter = new Filters();
	String buttonname = "Export";
	ExcelReader reader = new ExcelReader();
	List<String> downloadReader_list = new ArrayList<String>();
	List<String> webTable_list  = new ArrayList<String>();
	
	public CommonObjectPage() {
		super();
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//*[contains(text(),'United States of America')]")
	WebElement selectCountry;
	
	@FindBy(xpath="//*[@class='market-details']//a")
	WebElement defaultCountry;
	
	@FindBy(xpath="//*[@id='globalHeader']//h1")
	WebElement payHomePage;	
	
	@FindBy(xpath="//*[@class='blocking-loader']//img")
	WebElement pageLoadSpinner;
	
	@FindBy(xpath = "//div[@class='mega-menu-navbar']/nav/a[2]")
	WebElement interactiveReport;
	
	@FindBy(xpath = "//div[@class='mega-menu-navbar']/nav/a[1]")
	WebElement marketOverview;
	
	@FindBy(xpath="//div[@class='right-container']/kfpayh-report-export-button//button")
	WebElement exportButton;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement feedBackSubmitFinal;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement feedBackSubmit;
	
	@FindBy(xpath="//table/tbody/tr/td[11]" )
	WebElement maxLike;
	
	@FindBy(xpath="//button/span//*[text()= ' Close ']")
	WebElement endButton;
	
	@FindBy(xpath="//*[@class='x-right']//button/span//*[text()= ' Export '] ")
	WebElement reportExport;
	
	@FindBy(xpath="//div[@class='textarea-container']/textarea")
	WebElement comment;
	
	@FindBy(xpath="(//*[@class='right-container'])[2]//kfpayh-report-chart-type-button[1]")
	WebElement reportPDFExport;
	
	@FindBy(xpath="(//*[@class='legend-container']//button)[1]")
	WebElement chartReport;
	
	@FindBy(xpath="(//*[@class='legend-container']//button)[2]")
	WebElement oneXmagnifier;
	
	@FindBy(xpath="(//*[@class='legend-container']//button)[3]")
	WebElement twoXmagnifier;

	@FindBy(xpath="(//*[@class='legend-container']//button)[4]")
	WebElement fourXmagnifier;
	
	@FindBy(xpath = "(//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-toggle")
	WebElement policyLinInd;
	
	@FindBy(xpath="((//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-input//input)[1]")
	WebElement inputMinPoint;
	
	@FindBy(xpath="((//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-input//input)[2]")
	WebElement inputMidPoint;
	
	@FindBy(xpath="((//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-input//input)[3]")
	WebElement inputMaxPoint;
	
	@FindBy(xpath="((//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-input//input)[4]")
	WebElement inputPayPer;
	
	@FindBy(xpath="//*[@class='legend-container']/kfpayh-report-chart-legend-button")
	WebElement chartDispBtn;
	
	@FindBy(xpath="(//*[@class='legend-container']/kfpayh-report-chart-zoom-level-select/button)[1]")
	WebElement onexZoom;
	
	@FindBy(xpath="(//*[@class='legend-container']/kfpayh-report-chart-zoom-level-select/button)[2]")
	WebElement twoxZoom;
	
	@FindBy(xpath="(//*[@class='legend-container']/kfpayh-report-chart-zoom-level-select/button)[3]")
	WebElement fourxZoom;
	
	@FindBy(xpath="(//*[@class='main-container']//kf-dropdown)[1]")
	WebElement chooseGradeGroup;
	
	@FindBy(xpath="(//*[@class='main-container']//kf-dropdown)[2]")
	WebElement choosePeerGroup;
	
	@FindBy(xpath="//*[text()= 'Select Peer Group']")
	WebElement selectPeerGroup;
	
	@FindBy(xpath="//*[text()= 'Grade Group']")
	WebElement selectGrade;
	
	//@FindBy(xpath="//*[@class='center']//kf-input//input")
	@FindBy(xpath="//kf-input//input")
	WebElement reportTitle;
	
	@FindBy(xpath="(//*[@class='center']//kfpayh-report-export-block)[1]//kf-radio-button[1]")
	WebElement gradeRB;
	
	@FindBy(xpath="(//*[@class='center']//kfpayh-report-export-block)[1]//kf-radio-button[2]")
	WebElement jobmatchRB;
	
	@FindBy(xpath="(//*[@class='center']//kfpayh-report-export-block)[2]//kf-radio-button[1]")
	WebElement marketRB;
	
	@FindBy(xpath="(//*[@class='center']//kfpayh-report-export-block)[2]//kf-radio-button[2]")
	WebElement clientvsmarketRB;
	
	List<String> selectedFilterElement_list = new ArrayList<String>();
	List<String> reportName_list = new ArrayList<String>();
	
	@FindBy(xpath="//*[@class='x-right']//button/span//*[text()= ' Export '] ")
	WebElement exportDownload;
	
	@FindBy(xpath="//*[@class='center-panel']")
	WebElement pageActive;
	
	@FindBy(xpath="(//*[@class='x-right']//kfpayh-report-export-block)[1]//kf-radio-button[1]")
	WebElement grade;
	
	@FindBy(xpath="(//*[@class='x-right']//kfpayh-report-export-block)[1]//kf-radio-button[2]")
	WebElement jobMatch;
	
	
	
	
	public void choose_the_country() {
		try {
			utils.delaySeconds(20);
			//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			String dashboard = wait.until(ExpectedConditions.visibilityOf(payHomePage)).getText();
			System.out.println(dashboard);			
			//wait.until(ExpectedConditions.visibilityOf(selectCountry)).isDisplayed();
			try {				
			utils.jsClick(driver, selectCountry);
			}catch(Exception e) {
				try {
				utils.delaySeconds(20);
				wait.until(ExpectedConditions.elementToBeClickable(selectCountry)).click();
				}catch(Exception n) {
					utils.jsClick(driver, defaultCountry);
				}
			}
			//wait.until(ExpectedConditions.elementToBeClickable(selectCountry)).click();
			//utils.jsClick(driver, selectCountry);		
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
	}
	
	public void click_on_interactive_report() {
		try {
			//utils.delaySeconds(20);
			
			try {
			//wait.until(ExpectedConditions.visibilityOf(pageLoadSpinner));
			//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			utils.delaySeconds(5);
			actions.moveToElement(interactiveReport).click().perform();
			}catch(Exception e) {
				utils.delaySeconds(15);
				actions.moveToElement(interactiveReport).click().perform();
				//wait.until(ExpectedConditions.elementToBeClickable(interactiveReport)).click();
			}
			
			System.out.println("code");
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage()); 
		}
	}
	
	public void click_on_market_overview() {
		try {
			//utils.delaySeconds(20);
			
			try {
			//wait.until(ExpectedConditions.visibilityOf(pageLoadSpinner));
			//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
				utils.delaySeconds(5);
			actions.moveToElement(marketOverview).click().perform();
			}catch(Exception e) {
				utils.delaySeconds(15);
				actions.moveToElement(marketOverview).click().perform();
				//wait.until(ExpectedConditions.elementToBeClickable(interactiveReport)).click();
			}
			
			System.out.println("code");
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
	}
	
	
	public void click_on_export_button() {
		try {
 			//utils.delaySeconds(); 		
			
			try {
				wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			utils.jsClick(driver, exportButton);
			}catch(Exception e) {
					utils.delaySeconds(10); 			
					String path = "//*[text()='" + buttonname + " " + "']";				
					utils.jsScroll(driver, path);
					utils.jsClick(driver, exportButton);
			}
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());

		}

	}
	
	
	public void click_on_the_close_button() {
		try {
			
			//utils.delaySeconds(3);
			//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			try {
			wait.until(ExpectedConditions.elementToBeClickable(reportExport)).click();
			}catch(Exception e) {
				wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
				wait.until(ExpectedConditions.elementToBeClickable(reportExport)).click();
				
			}
			
			try {
				utils.delaySeconds(5);
				utils.jsClick(driver, endButton);
			}catch(Exception e) {
				utils.delaySeconds(10);				
				wait.until(ExpectedConditions.elementToBeClickable(endButton)).click();
			}
			//handleWindows();
			if(flag) {
				utils.delaySeconds(5);
				try {
					driver.switchTo().frame(1);	        
			        //String data= driver.findElement(By.xpath("//div[@class='notranslate']")).getText();
			        //System.out.println(data);	
			        wait.until(ExpectedConditions.elementToBeClickable(maxLike)).click();
			        wait.until(ExpectedConditions.elementToBeClickable(feedBackSubmit)).click();
			        utils.delaySeconds(2);
			        wait.until(ExpectedConditions.elementToBeClickable(comment)).sendKeys("Feedback provided from Automation Script.");
			        wait.until(ExpectedConditions.elementToBeClickable(feedBackSubmitFinal)).click();
			        driver.switchTo().defaultContent();
			        flag = false;
				}catch(Exception e) {
					flag = false;
				}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());

		}

	}
	
	
	public void select_on_magnifier_button(String magnifier) {
		try {
			String isPageAvl = pageActive.getAttribute("class");
			//System.out.println(isPageAvl);
			wait.until(ExpectedConditions.elementToBeClickable(reportPDFExport)).click();			
			wait.until(ExpectedConditions.elementToBeClickable(chartReport)).click();			
			if(magnifier.equalsIgnoreCase("2x")) {
			wait.until(ExpectedConditions.elementToBeClickable(twoXmagnifier)).click();
			//click_on_export_button();
			}else if(magnifier.equalsIgnoreCase("4x")) {
			wait.until(ExpectedConditions.elementToBeClickable(fourXmagnifier)).click();
			//click_on_export_button();
			}
			wait.until(ExpectedConditions.elementToBeClickable(chartReport)).click();
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage()); 
		}
		
	}
	
	public void choose_policy_line_indicator_as_enable() {
		try {
			utils.jsClick(driver, reportPDFExport);
			utils.delaySeconds(10);
			try {
				utils.jsClick(driver, policyLinInd);
			} catch (Exception e) {
				utils.delaySeconds(6);
				utils.jsClick(driver, policyLinInd);			}
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		
	}

	public void provide_min_mid_and_max_policy_dispersion_values() {
		try {
			
			String low = Integer.toString(utils.randomNumberFromAndTo(1, 100));
			wait.until(ExpectedConditions.elementToBeClickable(inputMinPoint)).sendKeys(low);
			ExtentCucumberAdapter.addTestStepLog("Given LOW value - " + low);

			String mid = Integer.toString(utils.randomNumberFromAndTo(200, 300));
			wait.until(ExpectedConditions.elementToBeClickable(inputMidPoint)).sendKeys(mid);
			ExtentCucumberAdapter.addTestStepLog("Given MID value - " + mid);

			String max = Integer.toString(utils.randomNumberFromAndTo(400, 500));
			wait.until(ExpectedConditions.elementToBeClickable(inputMaxPoint)).sendKeys(max);
			ExtentCucumberAdapter.addTestStepLog("Given MAX Value - " + max);
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		
	}

	public void provide_raise_or_lower_pay_percent_value() {
		try {
			String per = Integer.toString(utils.randomNumberFromAndTo(-100, 500));
			wait.until(ExpectedConditions.elementToBeClickable(inputPayPer)).sendKeys(per);
			WebElement webElement = driver.findElement(By.xpath("((//*[@class='center-section']//kfpayh-policy-pay-market-controls)//kf-input//input)[4]"));
			webElement.sendKeys(Keys.TAB);
			ExtentCucumberAdapter.addTestStepLog("Given Raise/Lower% value - " + per);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void provide_raise_or_lower_market_percent_value() {
		// TODO Auto-generated method stub
		
	}

	public void select_default_grade_group_and_peer_group() {
		try {
			utils.delaySeconds(6);
			wait.until(ExpectedConditions.elementToBeClickable(chooseGradeGroup)).click();
			utils.jsClick(driver, selectGrade);
			wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
			wait.until(ExpectedConditions.elementToBeClickable(choosePeerGroup)).click();
			utils.jsClick(driver, selectPeerGroup);

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());

		}
		
	
		
	}

	public void provide_the_report_title_and_click_export(String reportName) {
		
		
		try {
			if(reportName.equalsIgnoreCase("JobMatch & ClientVsMarket")) {
				utils.delaySeconds(5);
				utils.jsScroll(driver, 0, -500);
			wait.until(ExpectedConditions.elementToBeClickable(jobmatchRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(clientvsmarketRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" - JM&CM");
			reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
			System.out.println(reportName);
			reportName_list.add(reportName);
			
		}else if (reportName.equalsIgnoreCase("Grade & ClientVsMarket")) {
			utils.delaySeconds(5);
			utils.jsScroll(driver, 0, -500);
			wait.until(ExpectedConditions.elementToBeClickable(gradeRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(clientvsmarketRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" - G&CM ");
			reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
			System.out.println(reportName);
			reportName_list.add(reportName);
			
		}else if (reportName.equalsIgnoreCase("JobMatch & Market")) {
			utils.delaySeconds(5);
			utils.jsScroll(driver, 0, -500);
			wait.until(ExpectedConditions.elementToBeClickable(jobmatchRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(marketRB)).click();
			wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" -JM&M ");
			reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
			System.out.println(reportName);
			reportName_list.add(reportName);
			
		}else {
			wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" - GM");
			reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
			System.out.println(reportName);
			reportName_list.add(reportName);
			
		}
			try {
				utils.delaySeconds(4);
				wait.until(ExpectedConditions.elementToBeClickable(exportDownload)).click();
			} catch (Exception e) {
				utils.delaySeconds(6);
				utils.jsClick(driver, exportDownload);
			}
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		
		
	}
	

	public void close_the_report_export_tab() {
		try {
			utils.delaySeconds(5);
			utils.jsClick(driver, endButton);
		}catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		
	}
	
	public void select_export_report_as_reportname_and_add_in_the_report_title_as_reporttitle_and_click_export(
			String selectReport, String reportName) {
		try {
			if(selectReport.equalsIgnoreCase("Grade")) {
				try {
				//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
				utils.delaySeconds(8);
				utils.jsClick(driver, grade);
			}catch(Exception e) {
				utils.delaySeconds(20);
	 			utils.jsClick(driver, grade);
			}
				wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" - "+reportName);
				reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
				System.out.println(reportName);
				reportName_list.add(reportName);
				//report name send to list for saved Query verification.
				
			}else {
				try {
				utils.delaySeconds(6);
	 			utils.jsClick(driver, jobMatch);
				}catch(Exception e) {
					utils.delaySeconds(20);
		 			utils.jsClick(driver, jobMatch);
					
				}
				wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).sendKeys(" - "+reportName);
				reportName = wait.until(ExpectedConditions.elementToBeClickable(reportTitle)).getText();
				System.out.println(reportName);
				reportName_list.add(reportName);
				//report name send to list for saved Query verification.
				
			}
			} catch (Exception e) {
				e.printStackTrace();
				Assert.fail(e.getMessage());
			}
		
	}

	public void verify_the_excel_export() {
		try {	
			//utils.delaySeconds(4);
			 //downloadReader_list = reader.excelreadFpage();
			 //System.out.println(downloadReader_list);			
			 webTable();
			
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}
		
	}
	public void webTable() {
		try {

		List<WebElement> col = driver
				.findElements(By.xpath("//*[@id='report-table']/div/div/table/thead/tr[1]/th"));
		System.out.println("No of cols are : " + col.size());
		List<WebElement> rows = driver
				.findElements(By.xpath("//*[@id='report-table']/div/div/table/tbody/tr/td[1]"));
		System.out.println("No of rows are : " + rows.size());
		webTable_list.clear();

		  for (int j=1;j<=1;j++)
		  {
			  for (int i=1;i<=col.size();i++)
			  { 
				  String   sRowValue= driver.findElement(By.xpath("//*[@id='report-table']/div/div/table/tbody//tr["+j+"]/td["+i+"]")).getText(); 
				  webTable_list.add(sRowValue);				  
			 }
		  }
		  System.out.println("List : "+ webTable_list.toString());
		  downloadReader_list = reader.excelreadFpage();
		  utils.whenTestingForOrderAgnosticEquality_ShouldBeTrue(downloadReader_list,webTable_list);
		  
		}catch(Exception e){
			e.printStackTrace();
			Assert.fail(e.getMessage()); 
		  }
	}
	
	
}
