package week4.day1;

public class Amazon extends CanaraBank{
	
	@Override
	public void internetBanking() {
		System.out.println("Internet Banking");
		
	}
	
	public static void main(String[] args) {
		Amazon printDetailsOfPayment = new Amazon();
		printDetailsOfPayment.cardPayments();
		printDetailsOfPayment.cashOnDelivery();
		printDetailsOfPayment.internetBanking();
		printDetailsOfPayment.upiPayments();
	}

}
