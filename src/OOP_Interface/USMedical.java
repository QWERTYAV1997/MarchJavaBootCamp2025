package OOP_Interface;

public interface USMedical extends WHO {
	
	//Interface methods can not have any method body - also called abstract method
	//method declaration - method prototype
	//no business logic in interface
	//can not create object of interface
	//These are abstract methods with no body called as Abstraction - Implementations are Hidden
	//Interfaces are 100% abstraction
	//Interface variables are default Static and Final 
	
	int MIN_FEE = 10;
	
	
	public void physioservice();
	
	public void dentalservice();
	
	public void oncoservice();
	
	public void emergencyservices();
	
	//after JDK 1.8 two major changes happened : 
	//1. we can have a static method with method body and this is not abstract method 
	
	public static void printbiling () {       //Static methods not override and only can be overloaded 
		System.out.println("US -- MEDICAL BILLING ");		
	}
	
	
	//2. we can have a default method with method body : a non static method 
	
	//default keyword only for interface 
	//Default method can be overridden in child class via a Public keyword
	//can be overridden via Using static keyword
    default void medicalRecords (){ 
    	System.out.println("US -- MEDICAL RECORDS");
	}
		
	

}
