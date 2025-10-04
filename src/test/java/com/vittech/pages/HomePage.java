package com.vittech.pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private Page page;
	
	
	// Object Repository
	
	private static String hm_Link="//span[text()='Dashboard']";
	private static String admin_Link="//span[text()='Admin']";

	public HomePage(Page page) 
	{
		this.page = page;
	}

	
	public boolean loginStatus()
	{
		try {
			return page.isVisible(hm_Link);
			
		} catch (Exception e) {
			
			e.printStackTrace();
			return false;
		}
	}
	
	
	public AdminPage navigateToAdmin()
	{
		try {
			page.click(admin_Link);
			return new AdminPage(page);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public DashboagPage navigateToDashboard()
	{
		try {
			page.click(hm_Link);
			return new DashboagPage(page);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
