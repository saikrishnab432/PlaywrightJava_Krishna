package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {
	
	@Test
	public void verifyTitle() {
		//this is sample updation of the project
		page.navigate("https://google.com/ncr");
		// Optional Handle Cookie popup
		if (page.isVisible("button:has-text('Accept all')")) {
			page.click("button:has-text('Accept all')");
		}
		System.out.println("Google NCR opened successfully....!");
		System.out.println("page Title:" + page.title());
	}

	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			// ctrl+shift+o to manage the imports
			Page page = browser.newPage();
			page.navigate("https://google.com");

			System.out.println("The page title is:" + page.title());
			browser.close();

		}
	}

}
