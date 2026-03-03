package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.Homepage;
import pages.Loginpage;

public class LoginTest2 extends BaseTest {

	@Test
	public void testplaywrightdemo() {

		Loginpage loginpage = new Loginpage(page); // ctrl+D to remove any line
		Homepage homepage = new Homepage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding Username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking Login Button");
		loginpage.clickLoginButton();

		test.info("Checking Home Page");
		homepage.clicktimeLink();

		test.info("all steps completed");

		// loginpage.Login("Admin", "admin123");

	}

	@Test
	public void testplaywrightdemo2() {

		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");

		// test.info("all steps completed");

		// loginpage.Login("Admin", "admin123");

	}
	
	@Test
	public void testplaywrightdemo3() {

		Loginpage loginpage = new Loginpage(page); // ctrl+D to remove any line
		//Homepage homepage = new Homepage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding Username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking Login Button");
		loginpage.clickLoginButton();

		//test.info("Checking Home Page");
		//homepage.clicktimeLink();

		test.info("all steps completed");

		// loginpage.Login("Admin", "admin123");

	}
	
}
