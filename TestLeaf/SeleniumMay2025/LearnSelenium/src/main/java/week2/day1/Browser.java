package week2.day1;

public class Browser {

	/*Classroom Activity:
		1) Create a Class named Browser
		2) Create 2 methods names launchBrowser() and loadUrl() with implementation
		3) return "Browser launched successfully" value in the launchBrowser() method
		4) Create an Object and call these methods.
		*/
	
	public String launchBrowser (String value) {
		return value;
	} 
	
	public void loadUrl() {
		
	}
	public static void main(String[] args) {
		Browser Value = new Browser();
		String  returnedValue= Value.launchBrowser("Browser launced Successfully");
		System.out.println(returnedValue);

	}

}
