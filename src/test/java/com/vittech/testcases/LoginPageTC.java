package com.vittech.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vittech.testbase.TestBase;

public class LoginPageTC extends TestBase {

	@Test(priority = 1)
	public void verifyLoginPageTitleTest() {
		String actual_Title = lp.getLoginPageTitle();
		Assert.assertEquals(actual_Title, "OrangeHRM");
	}

	@Test(priority = 2)
	public void verifyLoginPageURLTest() {
		String actual_URL = lp.getLoginPageURL();
		Assert.assertEquals(actual_URL, prop.getProperty("app_url"));
	}

	@Test(priority = 3)
	public void verifyOrangeHRMLogoTest() throws InterruptedException {

		boolean status = lp.verifyOrangeHRMLogo();
		Assert.assertTrue(status);
	}

}
