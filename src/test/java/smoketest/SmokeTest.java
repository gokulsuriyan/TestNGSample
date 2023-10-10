package smoketest;

import org.testng.annotations.Test;

import pages.LoginPage;
import utilitiy.BaseTest;

public class SmokeTest extends BaseTest{
	@Test
	public void validateHomepage() {
	LoginPage loginPage = getPageFactory().loginPage();
	loginPage.login();
	}
}
