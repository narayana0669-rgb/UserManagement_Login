package com.usermanagement.basecom.usermanagement.testcase;

import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest_02;
import com.usermanagement.pageobjects.LoginPAge_02;

public class LoginTest_02 extends BaseTest_02 {

	
	@Test
	public void execute() {
		loginPg.passUnnName("admin");
		loginPg.passPassword("admin@123");
		loginPg.clickLogin();
		
	}
	
}
