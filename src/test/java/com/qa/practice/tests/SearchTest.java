package com.qa.practice.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.practice.base.BaseTest;

public class SearchTest extends BaseTest {

	@BeforeClass
	public void searchSetup() throws InterruptedException {
		accountPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@Test
	public void searchResultTest() {
		searchResultPage = accountPage.doSearch("MacBook");
		int actCount = searchResultPage.getResultProductCount();
		Assert.assertEquals(actCount, 3);
	}

}
