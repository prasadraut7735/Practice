package com.qa.practice.pages;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductInfoPage {

	private WebDriver driver;
	private Map<String, String> productMap;
	private By header = By.tagName("h1");
	private By productImages = By.cssSelector("ul.thumbnails img");
	private By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]//li");
	private By priceData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]//li");

	public ProductInfoPage(WebDriver driver) {
		this.driver = driver;
	}

	public String getPorductHeader() {
		String headertext = driver.findElement(header).getText();
		System.out.println("Product header is: " + headertext);
		return headertext;
	}

	public int getProductImagesCount() {
		int imageCount = driver.findElements(productImages).size();
		System.out.println("Image count is: " + imageCount);
		return imageCount;
	}



	public Map<String, String> getProductDetailsMap() {
//		productMap = new HashMap<String, String>();
//		productMap = new LinkedHashMap<String, String>(); // Maintain insertion order
		productMap = new TreeMap<String, String>(); // Maintain order{Alphabetic order}
		
		productMap.put("ProductHeader", getPorductHeader());
		productMap.put("ProductImageCount", String.valueOf(getProductImagesCount()));
		getProductMetaData();
		getPriceData();
		return productMap;
	}
	
	
	/**
	 * Brand: Apple 
	 * Product Code: Product 14 
	 * Availability: Out Of Stock
	 */
	private void getProductMetaData() {
		List<WebElement> metaList = driver.findElements(productMetaData);
		for (WebElement e : metaList) {
			String text = e.getText();
			String meta[] = text.split(":");
			String metaKey = meta[0].trim();
			String metaValue = meta[1].trim();
			System.out.println("Full product details: " + productMap);
			productMap.put(metaKey, metaValue);
		}
	}
	// $122.00
	// Ex Tax: $100.00
	private void getPriceData() {
		List<WebElement> priceList = driver.findElements(priceData);
		String productPrice = priceList.get(0).getText();
		String exTaxPrice = priceList.get(1).getText().split(":")[1].trim();
		productMap.put("ProductPriceKey", productPrice);
		productMap.put("ExTaxPrice", exTaxPrice);
	}
}
