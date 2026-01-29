package week4.day1;

public abstract class CanaraBank implements Payments{
	
	public void cashOnDelivery() {
		System.out.println("Cash On Delivery");	
	}

	public void upiPayments() {
		System.out.println("UPI Payment");	
	}

	public void cardPayments() {
		System.out.println("Card Payment");	
	}

	public abstract void internetBanking();


}
