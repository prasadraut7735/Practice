package com.qa.practice.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.practice.base.BaseTest;
import com.qa.practice.utils.ExcelUtil;

public class RegistrationPageTest extends BaseTest {

	@BeforeClass
	public void regPageSetUp() throws InterruptedException {
		regPage = loginPage.navigateToRegistrationPage();
	}

	@DataProvider
	public Object getUsers() {
		return new Object[][] { { "Vikas", "Sharma", "9765821", "Passport11", "Yes" },
				{ "Prasad", "Raut", "2345821", "Passport11", "No" },
				{ "Vijay", "Dubey", "98764431", "Passport11", "Yes" } };
	}

	@DataProvider
	public Object getExcelData() {
		return ExcelUtil.userData("Register");
	}

	@Test(dataProvider = "getExcelData")
	public void userRegistrationTest(String firstName, String lastName, String telephoneNmb, String password,
			String subcriber) throws InterruptedException {

		Assert.assertTrue(regPage.registerTheUser(firstName, lastName, telephoneNmb, password, subcriber));
	}
}
