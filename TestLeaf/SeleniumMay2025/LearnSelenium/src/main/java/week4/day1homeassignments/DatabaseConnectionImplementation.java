package week4.day1homeassignments;

//Implement the interface in a Concrete class.
public class DatabaseConnectionImplementation implements DatabaseConnection{

	public static void main(String[] args) {
		DatabaseConnectionImplementation databaseDetails = new DatabaseConnectionImplementation();
		databaseDetails.connect();
		databaseDetails.executeUpdate();
		databaseDetails.disconnect();

	}

	 // Provide concrete implementations for the abstract methods in the Concrete class. 
	public void connect() {
		System.out.println("Connect the Database");
		
	}

	
	public void disconnect() {
		System.out.println("DisConnect the database");
		
	}

	
	public void executeUpdate() {
		System.out.println("Update the database");
		
	}

}
