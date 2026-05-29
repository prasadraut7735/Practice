package com.qa.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.practice.utils.ElementUtil;

public class LoginPage {
	private WebDriver driver;

	// Private By locator
	private final By email = By.cssSelector("#input-email");
	private final By pwd = By.cssSelector("#input-password");
	private final By loginBtn = By.cssSelector("input.btn-primary");
	private final By forgetPwdLink = By.linkText("Forgotten Password");
	private final By registerLink = By.linkText("Register");
	ElementUtil eleUtil;

	// Public page constructor...
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		eleUtil =  new ElementUtil(driver);
	}

	// Public page actions/methods
	public String getLoginPageTitle() {
		String title = driver.getTitle();
		System.out.println("Login page title is " + title);
		return title;
	}

	public String getLoginPageUrl() {
		String url = driver.getCurrentUrl();
		System.out.println("Login page url is " + url);
		return url;
	}

	public boolean isForgetPwdLinkExist() {
		return driver.findElement(forgetPwdLink).isDisplayed();
	}

	public AccountPage doLogin(String username, String password) throws InterruptedException {
		System.out.println("User credentials: " + username + ":" + password);
		eleUtil.doSendKeys(email, username);
		eleUtil.doSendKeys(pwd, password);
		eleUtil.doClick(loginBtn);
		Thread.sleep(2000);
		return new AccountPage(driver);
	}

	public RegistrationPage navigateToRegistrationPage() throws InterruptedException {
		Thread.sleep(3000);
		eleUtil.doClick(registerLink);
//		driver.findElement(registerLink).click();
		return new RegistrationPage(driver);
	}
}
