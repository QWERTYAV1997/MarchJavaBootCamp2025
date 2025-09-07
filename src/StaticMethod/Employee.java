package StaticMethod;

public class Employee {
	
	public void getMail() {
		System.out.println("get mail");
	}
	
	public static void sendMail() {
		System.out.println("send mail");
	}
	

	   public static void main(String args[]) { 
		   
	   //Main method is always called by JVM and a caller method 
	   //No business logic to be written in main method there fore void
	   //Why static ? 
	   //Answer : Since no business Logic available and JVM directly calls it otherwise JVM have to always create object of Class to call main()
	   //String args: is an string array parameter and JVM will return string array variable so variable could be anything 
		
	   //System.out.println(args[0]); //Index 0 out of bounds for length 0-AIOB
		   
       //1 for non static method we need to create the Object of the class 
		Employee e1 = new Employee();  // object created inside the Heap memory 
		
		e1.getMail();
		e1.sendMail(); //The static method sendMail() from the type Employee should be accessed in a static way so not right way
		
		//2.Call it directly 
		sendMail();
		
		//2nd way using class name : Best way to access with class name only static methods and variables .
		//no non static methods or variables are being called with this 
		Employee.sendMail();
		
		
		
		
		
		
		
		
		
		
		
	}

}
