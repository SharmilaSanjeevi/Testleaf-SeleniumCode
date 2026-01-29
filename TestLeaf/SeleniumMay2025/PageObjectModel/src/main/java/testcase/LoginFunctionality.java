package testcase;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class LoginFunctionality extends BaseClass{
	
	@BeforeTest
	public void setValues() {
		filename="Login";

	}
	
	@Test(dataProvider="fetch")
	public void runLogin(String username, String password) {
		

		LoginPage lp = new LoginPage(driver);
		lp.enterUsername(username)
		.enterPassword(password)
		.clickLoginButton();

	}

}
