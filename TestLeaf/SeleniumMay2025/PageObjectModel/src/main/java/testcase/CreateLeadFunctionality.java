package testcase;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;

public class CreateLeadFunctionality extends BaseClass{
	
	@BeforeTest
	public void setValues() {
		filename="CreateLead";

	}
	
	@Test(dataProvider="fetch")
	public void runCreateLead(String user, String pass, String company, String firstName, String lastName) {


		LoginPage lp = new LoginPage(driver);
		lp.enterUsername(user)
		.enterPassword(pass)
		.clickLoginButton()
		.clickCrmsfa()
		.clickLeadsLink()
		.clickCreateLeadLink()
		.enterCompanyName(company)
		.enterFirstName(firstName)
		.enterLastName(lastName)
		.clickCreateLeadButton()
		.verifyLead();
		

	}

}
