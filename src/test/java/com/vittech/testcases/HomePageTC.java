package com.vittech.testcases;

import org.testng.annotations.Test;

import com.vittech.pages.HomePage;
import com.vittech.testbase.TestBase;

public class HomePageTC extends TestBase{
	
	
	
	private HomePage hm;
	
	@Test(priority = 1)
	public void verifyOrangeHRMLoginTest()
	{

//		lp.setUsername("Admin");
//		lp.setPassword("admin123");
		
		lp.setUsername(prop.getProperty("username"));
		lp.setPassword(prop.getProperty("password"));
		hm = lp.clickOnLoginBtn();
	}
	
	@Test(priority = 2)
	public void navigateToAdminPageTest() 
	{		
		hm.navigateToAdmin();
	}
	
	@Test(priority = 3)
	public void navigateToDashboardTest() 
	{		
		hm.navigateToDashboard();
	}

}
