package com.qa.practice.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.practice.exceptions.BrowserException;

public class DriverFactory {

	WebDriver driver;
	Properties prop;
	public static String isHighligh;

	/**
	 * This method is used to initialize the driver based on given browser name
	 * 
	 * @param browserName
	 * @return
	 */
	public WebDriver initDriver(Properties prop) {
		String browserName = prop.getProperty("browser");
		System.out.println("Browser name is: " + browserName);

		isHighligh = prop.getProperty("highlight");

		OptionsManager op = new OptionsManager(prop);

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver(op.getChromeOption());
			break;
		case "firefox":
			driver = new FirefoxDriver(op.getFirefoxOption());
			break;
		case "edge":
			driver = new EdgeDriver(op.getEdgeOption());
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			throw new BrowserException("===INVALID BROWSER NAME===");
		}

		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		return driver;
	}

	public Properties initProp() {
		prop = new Properties();
		try {
			FileInputStream ip = new FileInputStream("./src/test/resources/config/qa.config.properties");
			prop.load(ip);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

}
