package com.vittech.testbase;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.vittech.pages.LoginPage;
import com.vittech.playwright_factory.PlaywightFactory;

public class TestBase {

	protected LoginPage lp;

	PlaywightFactory playwightFactory;
	protected Page page;
	protected Properties prop;

	@BeforeTest
	public void setup() {

		playwightFactory = new PlaywightFactory();
		prop = playwightFactory.getProperties();
		page = playwightFactory.browserFactory(prop);
		
		lp = new LoginPage(page);

	}

	@AfterTest
	public void teardown() {

		page.context().browser().close();
	}
}
