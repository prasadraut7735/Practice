package com.qa.practice.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.practice.factory.DriverFactory;

public class ElementUtil {

	private WebDriver driver;
	private Actions act;
	JavascriptUtil js;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);
		js = new JavascriptUtil(driver);
	}

	public WebElement getElement(By locator) {
		WebElement element = driver.findElement(locator);
		if (Boolean.parseBoolean(DriverFactory.isHighligh)) {
			js.flash(element);
		}
		return element;
	}

	public void doClick(By locator) {
		getElement(locator).click();
	}

	public String getElementText(By locator) {
		String text = driver.findElement(locator).getText();
		return text;
	}

	private void nullCheck(CharSequence value) {
		if (value == null || value.length() == 0) {
			throw new IllegalArgumentException("Value should not be null");
		}
	}

	public void doSendKeys(By locator, String inputValue) {
		driver.findElement(locator).clear();
		nullCheck(inputValue);
		getElement(locator).sendKeys(inputValue);
	}

	// For buffer/builder and Sting : CharSe: Interface implement
	// buffer-builder-string
	public void doSendKeys(By locator, CharSequence inputValue) {
		nullCheck(inputValue);
		getElement(locator).sendKeys(inputValue);
	}

	public String getDomAttributeValue(By locator, String attribute) {
		nullCheck(attribute);
		String attributeValue = getElement(locator).getDomAttribute(attribute);
		System.out.println(attributeValue);
		return attributeValue;
	}

	public String getDomPropertyValue(By locator, String property) {
		nullCheck(property);
		String propertyValue = getElement(locator).getDomProperty(property);
		System.out.println(propertyValue);
		return propertyValue;
	}

	public boolean isDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not available: " + locator);
			e.printStackTrace();
			return false;
		}

	}

	public boolean isEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not available: " + locator);
			e.printStackTrace();
			return false;
		}
	}

	public boolean isSelected(By locator) {
		try {
			return getElement(locator).isSelected();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not available: " + locator);
			e.printStackTrace();
			return false;
		}
	}

//=====================FindElements Util========================//

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public int getElementsCount(By locator) {
		int eleCount = getElements(locator).size();
		System.out.println(eleCount);
		return eleCount;
	}

	public List<String> getElementTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> textList = new ArrayList<String>();
		getElementsCount(locator);
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length() != 0) {
				System.out.println(text);
				textList.add(text);
			}
		}
		return textList;
	}

	public boolean checkElementDisplayed(By locator) {
		if (getElements(locator).size() == 1) {
			System.out.println("Element" + locator + "is displayed one time on page");
			return true;
		}
		return false;
	}

	public boolean checkElementDisplayed(By locator, int expectedCount) {
		if (getElements(locator).size() == expectedCount) {
			System.out.println("Element is displayed: " + expectedCount + " times");
			return true;
		}
		return false;
	}

	/**
	 * ClickElement from the list of WebElement
	 * 
	 * @param value
	 * @param locator
	 */
	public void clickedElementMenthod(String value, By locator) {

		List<WebElement> eleList = driver.findElements(locator);

		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(value)) {
				e.click();
				break;
			}

		}
	}

	// ============================================================//
	public void googleSearch(By locator, String expectedValue) {
		List<WebElement> eleList = driver.findElements(locator);

		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equalsIgnoreCase(expectedValue)) {
				e.click();
				break;
			}
		}

	}

	// ==========Select base Drop-down util=============//
	public boolean doSelectDropdownByIdex(By locator, int index) {
		try {
			Select select = new Select(getElement(locator));
			select.selectByIndex(index);
			return true;
		} catch (NoSuchElementException e) {
			System.out.println("Element with index" + index + " is not visible");
			return false;
		}

	}

	public boolean doSelectDropdownByValue(By locator, String value) {
		try {
			Select select = new Select(getElement(locator));
			select.selectByValue(value);
			return true;
		} catch (NoSuchElementException e) {
			System.out.println("Element with index" + value + " is not visible");
			return false;
		}

	}

	public boolean doSelectDropdownByVisibleText(By locator, String text) {
		try {
			Select select = new Select(getElement(locator));
			select.selectByVisibleText(text);
			return true;
		} catch (NoSuchElementException e) {
			System.out.println("Element with index" + text + " is not visible");
			return false;
		}

	}

	// ========== Drop-down using select class =====================//
	public boolean selectDropDownValue(By locator, String value) {
		boolean flag = false;
		Select select = new Select(getElement(locator));
		List<WebElement> eleList = select.getOptions();
		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(value)) {
				e.click();
				flag = true;
				break;
			}
		}
		if (flag) {
			System.out.println("Value" + value + "is selected");
			System.out.println("Pass");
			return true;
		} else {
			System.out.println("Value" + value + "is not selected");
			System.out.println("Fail");
			return false;
		}

	}

	public List<String> selectDropDownValue(By locator) {
		List<String> optionsValueList = new ArrayList<String>();
		Select select = new Select(getElement(locator));
		List<WebElement> eleList = select.getOptions();
		for (WebElement e : eleList) {
			String text = e.getText();
			optionsValueList.add(text.trim());
		}
		return optionsValueList;

	}

	public boolean selectDropDownValue(By locator, List<String> expectList) {

		List<String> optionsValueList = new ArrayList<String>();
		Select select = new Select(getElement(locator));
		List<WebElement> eleList = select.getOptions();
		for (WebElement e : eleList) {
			String text = e.getText();
			optionsValueList.add(text.trim());
		}
		if (optionsValueList.containsAll(expectList)) {
			return true;
		} else {
			return false;
		}

	}

	// ========== Drop-down without select class =====================//
	public boolean doSelectDropdownValue(By locator, String value) {
		boolean flag = false;
		List<WebElement> eleList = driver.findElements(locator);

		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.equals(value)) {
				e.click();
				flag = true;
				break;
			}
		}
		if (flag) {
			System.out.println("====Value " + value + " is visible");
			return true;
		} else {
			System.out.println("====Value " + value + " is not visible");
			return false;
		}

	}

	/**
	 * This method is used to select the multiple value from Drop-down: 1. Single
	 * selection is allowed 2. Multiple Selection is allowed 3. Selection of all is
	 * also possible.
	 * 
	 * @param selectDropDown
	 * @param dropDownList
	 * @param valueToBeSelected
	 */
	public void multiSelectDropDown(By selectDropDown, By dropDownList, String... valueToBeSelected) {

		doClick(selectDropDown);
		List<WebElement> eleList = getElements(dropDownList);
		if (valueToBeSelected[0].equalsIgnoreCase("All")) {
			// do select all drop-down list
			for (WebElement e : eleList) {
				e.click();
			}

		} else {

			for (WebElement e : eleList) {
				String text = e.getText();
				for (String value : valueToBeSelected) {
					if (text.trim().equals(value)) {
						e.click();
						break;
					}
				}

			}

		}
	}

	// ========== Actions Utils =====================//

	public void handleParentSubMenu(By parentMenu, By subMenu) {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(parentMenu)).click(driver.findElement(subMenu)).build().perform();
	}

	public void doMoveToElement(By locator) throws InterruptedException {
		act.moveToElement(getElement(locator)).build().perform();
		Thread.sleep(2000);
	}

	public void hanle4LevelMenuHandling(By selectMenu, By selectLevel1, By selectLevel2, By selectLevel3)
			throws InterruptedException {
		doClick(selectMenu);
		Thread.sleep(2000);
		doMoveToElement(selectLevel1);
		doMoveToElement(selectLevel2);
		doClick(selectLevel3);
		Thread.sleep(2000);
	}

	public void doActionsClick(By locator) {
		act.click(getElement(locator)).build().perform();
	}

	public void doActionsSendKeys(By locator, String value) {
		act.sendKeys(getElement(locator), value).build().perform();
	}

	public void doActiobsSendKeysWithPause(By locator, String value, long pause) {
		char[] ch = value.toCharArray();
		for (char e : ch) {
			act.sendKeys(getElement(locator), String.valueOf(e)).pause(pause).build().perform();
		}
	}

	// ================= Wait Utils ===================//

	/**
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible.
	 * 
	 * @param timeout
	 * @param locator
	 */
	public WebElement waitForElementPresence(int timeout, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * and visible. Visibility means that the element is not only displayed but also
	 * has a height and width that is greater than 0.
	 * 
	 * @param timeout
	 * @param locator
	 */
	public WebElement waitForElementVisible(int timeout, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void clickWithWait(int timout, By locator) {
		waitForElementVisible(timout, locator).click();
	}

	/**
	 * An expectation for checking an element is visible and enabled such that you
	 * can click it.
	 * 
	 * @param locator
	 * @param timeout
	 */
	public void clickWhenReady(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public void sendKeysWithWait(int timout, By locator, CharSequence... value) {
		waitForElementVisible(timout, locator).sendKeys(value);
	}

	/**
	 * An expectation for checking that there is at least one element present on a
	 * web page.
	 * 
	 * @param locator
	 * @param timeout
	 * @return
	 */
	public List<WebElement> waitForAllElementsPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	/**
	 * An expectation for checking that all elements present on the web page that
	 * match the locator are visible. Visibility means that the elements are not
	 * only displayed but also have a height and width that is greater than 0.
	 * 
	 * 
	 * @param locator
	 * @param timeout
	 * @return
	 */
	public List<WebElement> waitForAllElementVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	// ============== Wait alert utility ================//

	// Automatic switch to alert as well
	public Alert waitForAlert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.alertIsPresent());
	}

	public void acceptAlert(int timeout) {
		waitForAlert(timeout).accept();
	}

	public void dismissAlert(int timeout) {
		waitForAlert(timeout).dismiss();
	}

	public void getTextAlert(int timeout) {
		waitForAlert(timeout).getText();
	}

	public void sendKeysAlert(int timeout, String value) {
		waitForAlert(timeout).sendKeys(value);
	}

	// ============== Wait Title utility ================//
	public String waitForTitleContains(int timeout, String fractionTitle) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleContains(fractionTitle));
			return driver.getTitle();
		} catch (TimeoutException e) {
			return null;
		}
	}

	public String waitForTitle(int timeout, String title) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			wait.until(ExpectedConditions.titleIs(title));
			return driver.getTitle();
		} catch (TimeoutException e) {
			return null;
		}
	}

	// ============== Wait URL utility ================//
	public String waitForURLContains(String fractionURL, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(fractionURL));
			return driver.getCurrentUrl();
		} catch (TimeoutException e) {
			return null;
		}

	}

	public String waitForURLIs(String URL, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlToBe(URL));
			return driver.getCurrentUrl();
		} catch (TimeoutException e) {
			return null;
		}

	}

	// ============== Wait Frame utility ================//
	// Timeout for each is different so keep it as it is
	public void waitForFrameandSwitchToIt(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
	}

	public void waitForFrameandSwitchToIt(String frameNameOrId, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameNameOrId));
	}

	public void waitForFrameandSwitchToIt(int frameIndex, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
	}

	public void waitForFrameandSwitchToIt(WebElement ele, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(ele));
	}

	// ============== Wait Window utility ================//
	public boolean waitForWindow(int widCount, int timeOut) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
			return wait.until(ExpectedConditions.numberOfWindowsToBe(widCount));
		} catch (Exception e) {
			System.out.println("Expected number of window are not correct");
			return false;
		}

	}
	// ============== Fluent Wait ===================//

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * and visible. Visibility means that the element is not only displayed but also
	 * has a height and width that is greater than 0.
	 * 
	 * @param locator
	 * @param timeout
	 * @param pollingTime
	 * @return
	 */
	public WebElement waitForElementVisibleWithFluentWait(By locator, int timeout, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeout))
				.pollingEvery(Duration.ofSeconds(pollingTime)).ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class).withMessage("===ELEMENT NOT FOUND===");
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	/**
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible.
	 * 
	 * @param locator
	 * @param timeout
	 * @param pollingTime
	 * @return
	 */
	public WebElement waitForElementPresenceWithFluentWait(By locator, int timeout, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeout))
				.pollingEvery(Duration.ofSeconds(pollingTime)).ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class).withMessage("===ELEMENT NOT FOUND===");
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public boolean IsPageLoaded(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		String flag = wait.until(ExpectedConditions.jsReturnsValue("document.readyState=='complete'")).toString();
		return Boolean.parseBoolean(flag);
	}
}