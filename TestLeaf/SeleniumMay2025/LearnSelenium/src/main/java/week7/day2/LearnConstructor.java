package week7.day2;

public class LearnConstructor {
	
	int id;
	String name;
	boolean status;
	
	public LearnConstructor() {
		System.out.println("Default Constructor");
	}
	
	public LearnConstructor(int id, String name) {
		this.id=id;
		this.name=name;
		//System.out.println(id);
		//System.out.println(name);
		System.out.println("Parametrized Constructor");
	}
	
	public static void main(String[] args) {
		LearnConstructor lc1 = new LearnConstructor();
		//System.out.println(lc.id);
		//System.out.println(lc.name);
		//System.out.println(lc.status);
		LearnConstructor lc2 = new LearnConstructor(6, "Muthu");
		System.out.println(lc2.id);
		System.out.println(lc2.name);
		
		
		
	}

}
