package com.usermanagement.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.usermanagement.browserfactory.BrowserManager_02;
import com.usermanagement.pageobjects.LoginPAge_02;

public class BaseTest_02 {
	
	protected WebDriver driver;
	protected LoginPAge_02 loginPg;

	@BeforeClass
	public void launchBrowser() {
		BrowserManager_02 manager = new BrowserManager_02();
		driver= manager.browser("chrome");
		driver.get("https://demoapps.qspiders.com/user-management/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginPg = new LoginPAge_02(driver);
	}
	@AfterClass
	public void terminateBrowser() {
	//driver.quit();	
	}
}

