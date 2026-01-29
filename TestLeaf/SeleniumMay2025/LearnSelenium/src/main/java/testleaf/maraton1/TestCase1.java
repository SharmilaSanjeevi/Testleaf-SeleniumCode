package testleaf.maraton1;

import org.openqa.selenium.edge.EdgeDriver;

public class TestCase1 {

	public static void main(String[] args) {
		// Launch the Browser
		EdgeDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		
		//Load the Url "https://www.pvrcinemas.com/";
		driver.get("https://www.pvrcinemas.com/");
		

	}
	

}
