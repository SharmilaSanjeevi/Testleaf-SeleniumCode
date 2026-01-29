package base;

import java.time.Duration;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class ProjectSpecificMethods {
	
	public EdgeDriver driver;
	
	@BeforeTest
	public void preCondition() {
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("http://leaftaps.com/opentaps");
		
		

	}
	
	@AfterTest
	public void postCondition() {
		driver.quit();
	}

}
