package com.qa.practice.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultPage {

	private WebDriver driver;
	private By resultProduct = By.xpath("//div[@class='product-thumb']//h4//a");
	

	public SearchResultPage(WebDriver driver) {
		this.driver = driver;
	}

	public int getResultProductCount() {
		List<WebElement> productList = driver.findElements(resultProduct);
		int productCount = productList.size();
		return productCount;
	}

	public ProductInfoPage selectProduct(String productName) {
		driver.findElement(By.linkText(productName)).click();
		return new ProductInfoPage(driver);
	}
}
