package pages;

import com.microsoft.playwright.Page;

public class Loginpage {
	private Page page;
	private final String usernameTextbox = "input[name='username']";    
			// private means this variable is private to the class and dont want to expose outside so we use private access modifier
	private final String passwordTextbox = "input[name='password']";	
			// final means the the input values remains the same and once it assigned it will be the same and wont change and to nobody accidentally change the credentials we use final
	private final String loginButton = "button[type='submit']";	
			// to keep locators safe and unchangeable we use private final
	
	public Loginpage(Page page) {
		this.page = page;
	}
	
	public void addUsername(String username) {
		
		page.fill(usernameTextbox, username);
	}
	
	public void addPassword(String password) {
		page.fill(passwordTextbox, password);
	}
	
	public void clickLoginButton() {
		page.click(loginButton);
	}
	
	public void Login(String username, String password) {
		page.fill(usernameTextbox, username);
		page.fill(passwordTextbox, password);
		page.click(loginButton);
	}
}

