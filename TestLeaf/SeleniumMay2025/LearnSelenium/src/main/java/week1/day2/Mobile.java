package week1.day2;

public class Mobile {
	
	//To perform an action - method
	//Declare the methods
	//call, text, photo, browse, pay
	//Naming Convention - camelcase
	//Naming should be like performing an action
	//makeCall, sentText, takePhoto, openBrowser, makePayment
	
	public void makeCall() {
		System.out.println("Make Call");
	}
	
	public void sentText() {
		System.out.println("Sent Text");

	}

	public static void main(String[] args) {
		Mobile mobile = new Mobile();
		mobile.makeCall();
		mobile.sentText();

	}

}
