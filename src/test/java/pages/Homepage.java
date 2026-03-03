package pages;

import com.microsoft.playwright.Page;

public class Homepage {
	private final Page page;
	//private final String timeLink = "getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(\"Time\"))";
	private final String timeLink = "oxd-text oxd-text--span oxd-main-menu-item--name";
	
	public Homepage(Page page) {
		this.page = page;
	}
	
	public void clicktimeLink() {
		//page.click(timeLink);
		page.locator(timeLink).click();
	}
}
