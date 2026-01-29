package week3.day3;

public class Edge extends Browser {
	
	public void takeSnap() {
		System.out.println("TakeSnap");

	}
	
	public void clearCookies() {
		System.out.println("Clear Cookies");

	}

	public static void main(String[] args) {
		Edge edgeBrowser = new Edge();
		edgeBrowser.openURL();
		edgeBrowser.takeSnap();
		edgeBrowser.clearCookies();
		edgeBrowser.closeBrowser();
		edgeBrowser.navigateBack();

	}

}
