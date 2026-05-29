package com.qa.practice.tests;

import org.testng.Assert;
import static com.qa.practice.constants.AppConstants.*;
import org.testng.annotations.Test;

import com.qa.practice.base.BaseTest;

public class LoginPageTest extends BaseTest {

	@Test(enabled = false)
	public void loginPageTitleTest() {
		String acttitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(acttitle, LOGIN_PAGE_TITLE);
	}

	@Test(enabled = false)
	public void loginPageUrlTest() {
		String actUrl = loginPage.getLoginPageUrl();
		Assert.assertTrue(actUrl.contains(LOGIN_PAGE_FRACTION_URL));
	}

	@Test(description = "Forgot Password Check")
	public void ForgetPwdLinkExistTest() {
		Assert.assertTrue(loginPage.isForgetPwdLinkExist());
	}

	@Test(priority = Short.MAX_VALUE)
	public void loginTest() throws InterruptedException {
		accountPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		Assert.assertEquals(accountPage.getAccPageTitle(), ACCOUNT_PAGE_TITLE);
	}
}
