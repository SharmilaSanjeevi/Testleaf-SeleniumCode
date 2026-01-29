package testcase;

import org.testng.annotations.Test;

import base.ProjectSpecificMethods;
import pages.LoginPage;

public class TC_003_CreateAccountFunctionality extends ProjectSpecificMethods {
	
	@Test
	public void runCreateAccount() {
		LoginPage lp = new LoginPage(driver);
		lp.enterUsername()
		.enterPassword()
		.clickLoginButton()
		.clickCrmsfa()
		.clickAccountLink()
		.clickCreateAccountLink()
		.enterAccountName()
		.clickCreateAccountButton()
		.verifyAccount();

	}

}
