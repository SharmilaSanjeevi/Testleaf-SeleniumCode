package week4.day1;

public class HDFC implements RBI{

	@Override
	public void mandatoryKyc() {
		System.out.println("PAN Card");
		
	}

	@Override
	public void depositAmount() {
		System.out.println("5 L");
		
	}

	public static void main(String[] args) {
		HDFC hdfcOptions = new HDFC();
		hdfcOptions.mandatoryKyc();
		hdfcOptions.depositAmount();
	}
}
