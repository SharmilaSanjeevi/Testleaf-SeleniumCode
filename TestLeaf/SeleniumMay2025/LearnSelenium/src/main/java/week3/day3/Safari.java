package week3.day3;


public class Safari extends Browser {
	
	public void readerMode() {
		System.out.println("Reader Mode");

	}
	
	public void fullScreenMode() {
		System.out.println("Full Screen Mode");

	}

	public static void main(String[] args) {
		Safari safariBrowser = new Safari();
		safariBrowser.openURL();
		safariBrowser.readerMode();
		safariBrowser.fullScreenMode();
		safariBrowser.closeBrowser();
		safariBrowser.navigateBack();
	}

}
