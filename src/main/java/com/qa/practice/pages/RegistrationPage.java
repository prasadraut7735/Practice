package com.qa.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.practice.utils.StringUtil;

public class RegistrationPage {

	private WebDriver driver;
	private By firstName = By.id("input-firstname");
	private By lastName = By.id("input-lastname");
	private By emailID = By.id("input-email");
	private By telephoneNmb = By.id("input-telephone");
	private By pwd = By.id("input-password");
	private By cfmPwd = By.id("input-confirm");

	private By subscribeYes = By.xpath("(//label[@class='radio-inline'])[position()=1]/input[@type='radio']");
	private By subscribeNo = By.xpath("(//label[@class='radio-inline'])[position()=2]/input[@type='radio']");

	private By agreeCheckbox = By.name("agree");
	private By continueBtn = By.cssSelector("input[type='submit']");

	private By successMessage = By.cssSelector("div#content h1");
	private By logout = By.linkText("Logout");
	private By registerLink = By.linkText("Register");

	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean registerTheUser(String firstName, String lastName, String telephoneNmb, String password,
			String subcriber) throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(this.firstName).sendKeys(firstName);
		driver.findElement(this.lastName).sendKeys(lastName);
		driver.findElement(this.emailID).sendKeys(StringUtil.randomEmail());
		driver.findElement(this.telephoneNmb).sendKeys(telephoneNmb);
		driver.findElement(this.pwd).sendKeys(password);
		driver.findElement(this.cfmPwd).sendKeys(password);

		if (subcriber.equalsIgnoreCase("Yes")) {
			driver.findElement(subscribeYes).click();
		} else {
			driver.findElement(subscribeNo).click();
		}

		driver.findElement(agreeCheckbox).click();
		driver.findElement(continueBtn).click();

		Thread.sleep(3000);
		String successMsg = driver.findElement(successMessage).getText();

		if (successMsg.contains("Your Account Has Been Created!")) {
			driver.findElement(logout).click();
			driver.findElement(registerLink).click();
			return true;
		}
		return false;
	}
}
