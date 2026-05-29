package com.qa.practice.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountPage {

	private WebDriver driver;

	private final By header = By.tagName("h2");
	private By search = By.name("search");
	private By searchIcon = By.cssSelector("button.btn-default");

	public AccountPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getAccPageTitle() {
		String title = driver.getTitle();
		System.out.println("Account page title is: " + title);
		return title;
	}

	public String getAccPageUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Account page url is: " + url);
		return url;
	}

	public List<String> getAccPageHeaders() {
		List<WebElement> textList = driver.findElements(header);
		int headerCount = textList.size();
		System.out.println("Header count is: " + headerCount);
		List<String> headerList = new ArrayList<String>();
		for (WebElement e : textList) {
			String text = e.getText();
			headerList.add(text);
		}
		System.out.println(headerList);
		return headerList;
	}

	public SearchResultPage doSearch(String searchKey) {
		driver.findElement(search).clear();
		driver.findElement(search).sendKeys(searchKey);
		driver.findElement(searchIcon).click();
		return new SearchResultPage(driver);
	}
}
