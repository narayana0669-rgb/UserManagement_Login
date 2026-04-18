package com.usermanagement.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;


public class BrowserManager_02 {

	private WebDriver driver;
	
	public WebDriver browser(String browserName) {
		switch(browserName) {
		case "chrome":driver = new ChromeDriver();
		break;
		case "edge": driver = new EdgeDriver();
		break;
		case "firefox": driver = new FirefoxDriver();
		break;
		default:
			Reporter.log("==browser not  matching==");
			Reporter.log("==only supports chrome/edge/firefox==");
		}
		return driver;	
	}
}
