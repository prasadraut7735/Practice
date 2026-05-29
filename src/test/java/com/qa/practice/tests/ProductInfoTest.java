package com.qa.practice.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.qa.practice.base.BaseTest;

public class ProductInfoTest extends BaseTest {

	@BeforeClass
	public void productInfoSetup() throws InterruptedException {
		accountPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}

	@DataProvider
	public Object[][] getProductTestData() {
		return new Object[][] { { "MacBook", "MacBook Air" }, { "MacBook", "MacBook" }, { "MacBook", "MacBook Pro" },
				{ "Samsung", "Samsung SyncMaster 941BW" }, { "Samsung", "Samsung Galaxy Tab 10.1" } };
	}

	@Test(dataProvider = "getProductTestData")
	public void searchResultTest(String key, String value) throws InterruptedException {
		searchResultPage = accountPage.doSearch(key);
		Thread.sleep(3000);
		productInfoPage = searchResultPage.selectProduct(value);
		String actHeader = productInfoPage.getPorductHeader();
		Assert.assertEquals(actHeader, value);
	}

	@DataProvider
	public Object[][] testDataForImageCount() {
		return new Object[][] { { "MacBook", "MacBook Air", 4 }, { "Imac", "iMac", 3 }, { "MacBook", "MacBook Pro", 4 },
				{ "Samsung", "Samsung SyncMaster 941BW", 1 }, { "Samsung", "Samsung Galaxy Tab 10.1", 7 } };
	}

	@Test(dataProvider = "testDataForImageCount")
	public void productImagesCountTest(String key, String value, int imgCount) throws InterruptedException {
		searchResultPage = accountPage.doSearch(key);
		Thread.sleep(3000);
		productInfoPage = searchResultPage.selectProduct(value);
		int actCount = productInfoPage.getProductImagesCount();
		Assert.assertEquals(actCount, imgCount);
	}

	/**
	 * Brand: Apple Product Code: Product 14 Availability: Out Of Stock
	 */
	@Test
	public void productInformationTest() {
		searchResultPage = accountPage.doSearch("MacBook");
		productInfoPage = searchResultPage.selectProduct("MacBook Air");
		Map<String, String> actProductDetails = productInfoPage.getProductDetailsMap();
		SoftAssert softAssert = new SoftAssert();

		softAssert.assertEquals(actProductDetails.get("Brand"), "Apple");
		softAssert.assertEquals(actProductDetails.get("Product Code"), "Product 17");
		softAssert.assertEquals(actProductDetails.get("ProductHeader"), "MacBook Air");
		softAssert.assertEquals(actProductDetails.get("ProductImageCount"), "4");
		softAssert.assertEquals(actProductDetails.get("ProductPriceKey"), "$1,202.00");
		softAssert.assertEquals(actProductDetails.get("ExTaxPrice"), "$1,000.00");
		softAssert.assertAll();
	}
}
