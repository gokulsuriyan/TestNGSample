package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.Status;

import repositories.Repositories;
import utilitiy.ExtentManager;
import utilitiy.PageBase;
import utilitiy.PageFactory;

public class LoginPage extends PageBase {

	
	public LoginPage(WebDriver driver, PageFactory pageFactory) {
		super(driver, pageFactory);
	}

	public LoginPage login() {
		
		loginURL("https://www.reliancedigital.in/");
		waitforClick(Repositories.nothanks,10);
		clickElement(Repositories.nothanks);
		
		
		return this;
	}
	

}
