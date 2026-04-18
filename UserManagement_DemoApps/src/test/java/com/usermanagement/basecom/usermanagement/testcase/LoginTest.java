package com.usermanagement.basecom.usermanagement.testcase;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest{
@Test
public void validateLogin() {
	loginpg.checkCreateLink();
	boolean checkUsnTf = loginpg.checkUsnTf();
	Assert.assertTrue(checkUsnTf);
	Reporter.log("checkUsnTf TC is pass",true);
	boolean checkPswTf = loginpg.checkPswTf();
	Assert.assertTrue(checkPswTf);
	Reporter.log("checkPswTf TC is pass",true);
	boolean checkLoginBtn = loginpg.checkLoginBtn();
	Assert.assertTrue(checkLoginBtn);
	Reporter.log("checkLoginBtn TC is Pass",true);
}
}