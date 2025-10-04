package com.vittech.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	// POM

	private static String companyLogo = "//img[@alt='company-branding']";
	private static String username_txt = "//input[@name='username']";
	private static String password_txt = "//input[@name='password']";
	private static String loginBtn = "//button[@type='submit']";

	private Page page;

	// constructor
	public LoginPage(Page page) {
		this.page = page;
	}

	public boolean verifyOrangeHRMLogo() throws InterruptedException {

		Thread.sleep(3000);
		return page.locator(companyLogo).isVisible();
	}

	public String getLoginPageTitle() {
		String title = page.title();
		System.out.println("App title is : " + title);
		return title;
	}

	public String getLoginPageURL() {
		String url = page.url();
		System.out.println("App url is " + url);
		return url;
	}

	public void setUsername(String username) {

		try {

			page.locator(username_txt).fill(username);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setPassword(String password) {

		try {

			page.locator(password_txt).fill(password);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public HomePage clickOnLoginBtn() {
		try {
			page.locator(loginBtn).click();
			return new HomePage(page);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
