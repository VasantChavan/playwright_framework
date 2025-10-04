package com.vittech.playwright_factory;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywightFactory {

	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;

	Properties prop;

	public Page browserFactory(Properties prop) {

		playwright = Playwright.create();
		String browser_name = prop.getProperty("browser").trim().toLowerCase();
		
		switch (browser_name) {
		case "chromium":
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "firefox":
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "webkit":
			browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "chrome":
			browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setChannel(browser_name).setHeadless(false));
			break;
		default:
			break;

		}

		browserContext = browser.newContext();
		page = browserContext.newPage();
		//page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		page.navigate(prop.getProperty("app_url"));
		return page;
	}

	public Properties getProperties() {

		try {
			File fs = new File("./src/test/resources/config/prop.properties");
			FileInputStream fins = new FileInputStream(fs);
			prop = new Properties();
			prop.load(fins);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return prop;
	}

}
