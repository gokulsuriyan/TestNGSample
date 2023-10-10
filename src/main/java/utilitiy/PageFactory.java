package utilitiy;

import org.openqa.selenium.WebDriver;

import pages.LoginPage;

public class PageFactory {
	protected WebDriver driver;
	
	public PageFactory(WebDriver driver) {
		this.driver = driver;
	}
	public LoginPage loginPage() {
		return new LoginPage(driver, this);
	}
	
}
