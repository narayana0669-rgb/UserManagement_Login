package com.usermanagement.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPAge_02 {

	protected WebDriver driver;
	
	private final By usnTf = By.id("username");
	private final By pswTf = By.id("password");
	private final By loginBtn = By.xpath("//button[.='Login']");
	private final By createAccLink = By.xpath("//a[.='Create an account']");
	
	public LoginPAge_02(WebDriver driver) {
		this.driver= driver;
	}
	
	public void passUnnName(String usn) {
		if(driver.findElement(usnTf).isEnabled()) {
			driver.findElement(usnTf).sendKeys(usn);
		}
	}
	public void passPassword(String psw) {
		if(driver.findElement(pswTf).isEnabled()) {
			driver.findElement(pswTf).sendKeys(psw);
		}
	}
	public void clickLogin() {
		if(driver.findElement(loginBtn).isEnabled()) {
			driver.findElement(loginBtn).click();
		}
	}
}

