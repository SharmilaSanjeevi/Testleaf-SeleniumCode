package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import base.ProjectSpecificMethods;

public class LoginPage extends ProjectSpecificMethods {
	
	public LoginPage(EdgeDriver driver) {
		this.driver=driver;
	}

	public LoginPage enterUsername() {
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		return this;
	}
	
	public LoginPage enterPassword() {
		driver.findElement(By.id("password")).sendKeys("crmsfa");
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
