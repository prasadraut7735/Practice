package com.qa.practice.tests;

import static com.qa.practice.constants.AppConstants.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.practice.base.BaseTest;

public class AccountPageTest extends BaseTest {
	
	@BeforeClass
	public void accPageSetup() throws InterruptedException {
		accountPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void accPageTitleTest() {
		String actTitle = accountPage.getAccPageTitle();
		Assert.assertEquals(actTitle, ACCOUNT_PAGE_TITLE);
	}

	@Test
	public void accPageUrlTest() {
		String actUrl = accountPage.getAccPageUrl();
		Assert.assertTrue(actUrl.contains(ACCOUNTS_PAGE_FRACTION_URL));
	}

	@Test
	public void accPageHeaderTest() {
		List<String> actHeaderList = accountPage.getAccPageHeaders();
		Assert.assertEquals(actHeaderList, EXPECTED_HEADER_LIST1);
	}
}
