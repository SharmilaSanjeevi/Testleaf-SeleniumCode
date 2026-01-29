package practiseprogram;

import org.openqa.selenium.chrome.ChromeDriver;

public class Week2Day1LaunchProgram {

	public static void main(String[] args) {
		// Launch the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Load the url
		driver.get("https://www.google.com/");
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//close the browser
		driver.quit();
		
		

	}

}
