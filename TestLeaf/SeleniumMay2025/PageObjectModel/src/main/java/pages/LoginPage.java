package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import base.BaseClass;

public class LoginPage extends BaseClass{
	
	public LoginPage(EdgeDriver driver) {
		this.driver=driver;
		
	}
	
	public LoginPage enterUsername(String user) {
		System.out.println(user);
		driver.findElement(By.id("username")).sendKeys(user);
		return this;
	}
	
	public LoginPage enterPassword(String pass) {
		System.out.println(pass);
		driver.findElement(By.id("password")).sendKeys(pass);
		return this;

	}
	
	public WelcomePage clickLoginButton() {
		driver.findElement(By.className("decorativeSubmit")).click();
		//Below two ways
		//1st way
		//WecomePage wp = new WelcomePage();
		//return wp;
		//2nd way
		return new WelcomePage(driver);

	}

}
