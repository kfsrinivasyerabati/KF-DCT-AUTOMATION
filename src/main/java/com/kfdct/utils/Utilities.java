package com.kfdct.utils;

import static org.junit.Assert.assertTrue;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.kfdct.utils.common.CommonVariable;
import com.kfdct.webdriverManager.DriverManager;

public class Utilities {

	List<String> dropDownItems = new ArrayList<String>();
	ArrayList<String> verifiLst = new ArrayList<String>();
	Random rand = new Random();
	WebDriverWait wait = DriverManager.getWait();
	
	@FindBy(xpath="//*[@class='blocking-loader']//img")
	WebElement pageLoadSpinner;

	public List<String> randomSelection(List<WebElement> AllCheckboxes, int count, By path, WebDriver driver) {
		int i = 1;
		List<String> addItems = new ArrayList<String>();
		try {
			addItems.clear();
			for (WebElement select : AllCheckboxes) {
				while (i <= count) {
					List<WebElement> options = driver.findElements(path);
					int list = rand.nextInt(options.size());
					String isVisible = options.get(list).getAttribute("class");
					//System.out.println(isVisible);
					if (!isVisible.contains("selected")) {
					
					try {
						options.get(list).click();
					} catch (Exception e) {
						delaySeconds(10);
					}
					System.out.println(options.get(list).isSelected());
					// options.get(list).isSelected();
					addItems.add(options.get(list).getText());
					i++;
				}
				}

				break;
			}
			addItems.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return addItems;
	}

	public void jsClick(WebDriver driver, WebElement element) {

		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", element);
	}

	public void jsScroll(WebDriver driver, String xpath) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();",
				driver.findElements(By.xpath(xpath)));
	}

	public List<String> strtoLst(String list) {
		int index = 0;
		try {
			// addItems.clear();
			String str[] = list.split("[\\r?\\n|\\r]");
			verifiLst = new ArrayList<String>(Arrays.asList(str));
			// verifiLst = (ArrayList<String>) Arrays.asList(str);
			verifiLst.remove(0);
			verifiLst.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return verifiLst;

	}

	public List<String> dropdown(WebDriver driver, By element, int value) {

		List<WebElement> dropDownTxt = driver.findElements(element);
		try {
			dropDownItems.clear();
			int size = dropDownTxt.size();
			/*
			 * for (int i = 0; i < size - 3; i++) { AllCheckboxes.get(i).click(); }
			 */
			if (size < value) {
				for (int i = 0; i < 3; i++) {
					dropDownTxt.get(i).click();
					dropDownItems.add(dropDownTxt.get(i).getText());
				}
			} else {
				for (int i = 0; i < value; i++) {
					dropDownTxt.get(i).click();
					dropDownItems.add(dropDownTxt.get(i).getText());
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dropDownItems;

	}

	@Test
	public void whenTestingForOrderAgnosticEquality_ShouldBeTrue(List<String> first, List<String> second) {
		assertTrue(first.size() == second.size() || first.containsAll(second) && second.containsAll(first));
	}

	public boolean isClickable(WebElement element, WebDriver driver) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public List<String> randomSelectionCountry(List<WebElement> AllCheckboxes, int count, By path, WebDriver driver) {
		List<String> addItems = new ArrayList<String>();
		int i = 1;
		boolean pass = true;
		try {
			addItems.clear();
			for (WebElement select : AllCheckboxes) {
				while (i <= count) {
					do {
						List<WebElement> options = driver.findElements(path);
						if (!options.isEmpty()) {
						int list = rand.nextInt(options.size());
						String isVisibl = options.get(list).getText();
						System.out.println(isVisibl);
						String isVisible = options.get(list).getAttribute("class");

						if (isVisible.equalsIgnoreCase("item visible")) {
							System.out.println(CommonVariable.ENVIRONMENT);
							
							options.get(list).click();
							addItems.add(isVisibl);
							pass = false;
						}
						i++;
						}
					} while (pass);

				}
				break;
			}
			// addItems.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return addItems;
	}

	public void delaySeconds(long secs) throws InterruptedException {
		TimeUnit.SECONDS.sleep(secs);
	}

	public boolean isEnable(WebDriver driver, By xpath) {
		boolean isGradeEnanble = false;
		try {
			isGradeEnanble = driver.findElement((xpath)).isEnabled();
			System.out.println("b4 return" + isGradeEnanble);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isGradeEnanble;
	}

	public static String currentDateTime() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH-mm-ss");
		LocalDateTime now = LocalDateTime.now();
		// System.out.println(a);
		return dtf.format(now);
	}

	public void onClickByXpath(String value, WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement webWElement;
		webWElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(value)));
		webWElement.click();
		// driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}

	public void onSendValue(String xpath, String value, WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement webWElement;
		webWElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		webWElement.sendKeys(value);
		// driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}

	public String readText(By value, WebDriver driver) {
		String text = null;
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
			// WebElement webWElement;
			text = wait.until(ExpectedConditions.visibilityOfElementLocated((value))).getText();
			// driver.findElement(xpath).getText();

		} catch (Exception e) {

		}
		return text;
	}

	public long currentMillis() {
		long cm = System.currentTimeMillis();
		
		return cm;
	}

	public String UniqueDateTime() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HHmmssyyyyMMdd");
		LocalDateTime now = LocalDateTime.now();
		String dateTime = dtf.format(now);
//		System.out.println(dtf.format(now));
		return dateTime;
	}

	public int randomNumberFromAndTo(int lowValue, int highValue) {

		Random random = new Random();
		int low = lowValue;
		int high = highValue;
		int result = random.nextInt(high - low) + low;

		return result;

	}

	public List<String> randomFilterSelection(List<WebElement> AllCheckboxes, int count, By path, WebDriver driver, WebElement filterItem) {
		int i = 1;
		List<String> addItems = new ArrayList<String>();
		Actions act = new Actions(driver);

		try {
			addItems.clear();
			for (WebElement select : AllCheckboxes) {
				while (i <= count) {
					List<WebElement> options = driver.findElements(path);
					if (!options.isEmpty()) {
						int list = rand.nextInt(options.size());
						// System.out.println(list);
						String checkbox = "";
							checkbox = options.get(list).getAttribute("class");
							if (!checkbox.contains("selected")) {
								//act.moveToElement(options.get(list)).click().perform();
								try {
									System.out.println("click");
									//delaySeconds(5);
									wait.until(ExpectedConditions.elementToBeClickable(options.get(list))).click();
								} 
								catch (Exception e) {
									System.out.println("---Scroll Action Required ---");
									delaySeconds(5);
									System.out.println("Check box --> "+list); 
									jsScroll(driver,0,-350);
									options.get(list).click();
								}
								System.out.println(checkbox);
								addItems.add(options.get(list).getText());
								i++;
						}
					}
				}
				break;
			}
			addItems.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return addItems;
	}

	public void jsScroll(WebDriver driver, int xaxis, int yaxis) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(" + xaxis + "," + yaxis + ")", "");
	}

	
	
	public List<String> randomSelectionMP(List<WebElement> AllCheckboxes, int count, By path, WebDriver driver) {
		int i = 1;
		List<String> addItems = new ArrayList<String>();
		try {
			addItems.clear();
			for (WebElement select : AllCheckboxes) {
				while (i <= count) {
					List<WebElement> options = driver.findElements(path);
					int list = rand.nextInt(options.size());
					/*String isVisibl = options.get(list).getText();
					System.out.println(isVisibl);*/
					String isVisible = options.get(list).getAttribute("class");
					System.out.println(isVisible);
					if (!isVisible.contains("selected")) {
					options.get(list).click();
					//System.out.println(options.get(list).isSelected());
					// options.get(list).isSelected();
					addItems.add(options.get(list).getText());
					i++;
					}
				}

				break;
			}
			addItems.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return addItems;
	}
	
	
	public List<String> randomSelectionPGF(List<WebElement> AllCheckboxes, int count, By path, WebDriver driver) {
		int i = 1;
		List<String> addItems = new ArrayList<String>();
		try {
			addItems.clear();
			for (WebElement select : AllCheckboxes) {
				while (i <= count) {
					List<WebElement> options = driver.findElements(path);
					if (!options.isEmpty()) {
					int list = rand.nextInt(options.size());
					/*String isVisibl = options.get(list).getText();
					System.out.println(isVisibl);*/
					String isVisible = options.get(list).getAttribute("class");
					System.out.println(isVisible);
					if (!isVisible.contains("selected")) {
					options.get(list).click();
					addItems.add(options.get(list).getText());
					i++;
					}
					delaySeconds(8);
					//wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
				}
				}
				break;
			}
			addItems.stream().sorted().collect(Collectors.toList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return addItems;
	}
	
	
	public Integer countInteger(String strng) {
		int val ;
		 char[] chars = strng.toCharArray();
	      StringBuilder sb = new StringBuilder();
	      for(char c : chars){
	         if(Character.isDigit(c)){
	            sb.append(c);
	         }
	      }
	      return val=Integer.valueOf(sb.toString());
	}	
	
	public String extractNumericValue(String str)
    {       
        str = str.replaceAll("[^0-9]", ""); // regular expression     
        str = str.replaceAll(" +", ""); 
        if (str.equals(""))
            return "-1";
 
        return str.trim();
    }

//	public void PageLoader() {
//		wait.until(ExpectedConditions.invisibilityOf(pageLoadSpinner));
//	}
}
