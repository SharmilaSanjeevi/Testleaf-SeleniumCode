package week2.day1;

public class ReturnTypeExample {
	//Void will not return anything
	//int
	public int sentMessage() {
		int number=6;
		return number;
	}

	public static void main(String[] args) {
		ReturnTypeExample redmiOptions=new ReturnTypeExample();
		int returnedValue = redmiOptions.sentMessage();
		System.out.println(returnedValue);
		

	}

}
