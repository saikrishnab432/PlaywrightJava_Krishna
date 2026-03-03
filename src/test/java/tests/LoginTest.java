package tests;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LoginTest extends BaseTest {

	@Test(enabled = false)
	public void test() {
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).press("Tab");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("CapsLock");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("CapsLock");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("Enter");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
		page.getByRole(AriaRole.TEXTBOX).nth(1).click();
		page.getByText("-- Select --").first().click();
		page.locator(".oxd-icon.bi-caret-up-fill.oxd-select-text--arrow").click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
		page.getByText("-- Select --").nth(1).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Leave")).click();
		page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Employee Name$"))).nth(4)
				.click();
		page.setDefaultTimeout(60000);
		page.locator(".oxd-autocomplete-text-input").click();
		page.getByText("* Required View").click();
		page.getByText("Employee Name * Required View").click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Recruitment")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info")).click();
		// assertThat(page.getByRole(AriaRole.HEADING, new
		// Page.GetByRoleOptions().setName("Personal Details"))).isVisible();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard")).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
		// assertThat(page.locator("form")).containsText("Username");
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Performance")).click();
		// assertThat(page.getByLabel("Sidepanel").getByRole(AriaRole.LIST)).containsText("Performance");
		page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Employee Reviews")).click();
		page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Employee Reviews")).click();
		// assertThat(page.locator("h5")).containsText("Employee Reviews");
		// assertThat(page.getByRole(AriaRole.TEXTBOX, new
		// Page.GetByRoleOptions().setName("Type for hints..."))).isEmpty();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("yyyy-dd-mm")).nth(1).click();
		page.getByText("3", new Page.GetByTextOptions().setExact(true)).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Performance")).click();
		// assertThat(page.locator("#app")).matchesAriaSnapshot("- heading \"Directory\"
		// [level=5]\n- button \"\"\n- separator\n- text: Employee Name\n- textbox
		// \"Type for hints...\"\n- text: Job Title -- Select --  Location -- Select --
		// \n- separator\n- button \"Reset\"\n- button \"Search\"");
	}

	@Test(enabled = false)
	public void test1() {
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		page.setDefaultTimeout(60000);
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("Enter");

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/time/viewEmployeeTimesheet");
		page.locator("form").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("View")).click();
		page.getByText("* Required View").click();
		page.getByText("* Required").click();
		page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Timesheets Pending Action")).click();
		// assertThat(page.getByRole(AriaRole.HEADING, new
		// Page.GetByRoleOptions().setName("Select Employee"))).isVisible();
		page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Select Employee")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).click();
		page.getByText("manda akhil user").first().click();
		page.getByText("-15-08 - 2022-21-08").click();
		page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("manda akhil user 2022-15-08"))
				.getByRole(AriaRole.BUTTON).click();
		// assertThat(page.locator("tbody")).containsText("Internal - Training and
		// Development");
		page.getByText("Internal - General HR Tasks").first().click();
		// assertThat(page.locator("tbody")).containsText("Internal - General HR
		// Tasks");
	}

	@Test(enabled = false)
	public void test2() {

		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Login
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

		// Assertion - Dashboard visible
		page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Dashboard")).waitFor();

		// Navigate to Time Module
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();

		// Click View without selecting employee
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View")).click();

		// Validate Required message
		// assertTrue(page.getByText("Required").isVisible());

		// Select Employee
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints..."))
				.fill("manda akhil user");

		page.getByText("manda akhil user").first().click();

		// Click View again
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View")).click();

		// Validate Timesheet loaded
		// assertTrue(page.locator("tbody")
		// .containsText("Internal - General HR Tasks"));
	}

	@Test
	public void testplaywrightdemo() {

		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// page.getByText("Username : AdminPassword :")
		// .click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).press("Tab");

		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();

		// page.getByRole(AriaRole.LINK,
		// new Page.GetByRoleOptions().setName("Performance")).isVisible();

		// page.getByLabel("Sidepanel")
		// .getByRole(AriaRole.LIST)
		// .containsText("Leave");
	}

}
