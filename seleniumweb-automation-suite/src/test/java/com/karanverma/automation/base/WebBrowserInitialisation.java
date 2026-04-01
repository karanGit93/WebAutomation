package com.karanverma.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebBrowserInitialisation {

	public WebDriver driver;

	public enum Browser {
		CHROME, FIREFOX, EDGECHROMIUM, EDGE, SAFARI

	}

	public WebDriver launchBrowser(Browser browser) {
		switch (browser) {
		case CHROME:
			WebDriverManager.chromedriver().setup(); // auto-downloads ChromeDriver
			driver = new ChromeDriver();
			break;

		case FIREFOX:
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;

		case EDGECHROMIUM:
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
			
		case EDGE:
			break;
			
		case SAFARI:
			WebDriverManager.safaridriver().setup();
			driver = new SafariDriver();
			break;
			
		default:
			break;
		}
		
		driver.manage().window().maximize();
		return driver;
		
	}

	public void endDriverInstance() {
		if (driver != null) {
	        driver.quit();
	    }
	}
}
