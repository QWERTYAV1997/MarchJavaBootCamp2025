package ConstructorsConcepts;

public class Employee {
	
	//Global variables 
	String name ;
	int age;
	double salary; 
	String dob;
	boolean isActive; 
	char gender;
	
//  CONSTRUCTOR Loaded in class loader 	
//  This is tedious way of creating multiple objects therefore we use constructor 
//  Constructors will be called moment we pass values
//  same name as class name and duplicate const are not allowed 
//  But we can overload constructor with diff. parameters 
//  CONST : Not a function and not return anything hence return type is not void
//  Const can't be static
//	Employee e1 = new Employee();		
//	Employee e2 = new Employee ();
// Constructor not have buss logic and buss logic should be written in function
	
//	public Employee () {//Also called default const : Constructor with 0 parameter
//		System.out.println("const..... with 0 parameter");	
//	}
//	
//	public Employee (int a) {//Constructor with 0 parameter
//		System.out.println("const..... with 1 parameter");	
//	}
//	
//	public Employee (int a , String b) {//Constructor with 0 parameter
//		System.out.println("const..... with 2 parameter");	
//	}
	
	public Employee (String name , int age ) {//Constructor with 0 parameter
	
		this.age = age ;    //with it can access global variable
		this.name = name; 
	}
	
	public Employee (String name , int age , String dob) {//Constructor with 0 parameter
		
		this.age = age ;    //with it can access global variable
		this.name = name;
		this.dob  = dob;
	}
	
    //Right click source >> CONST field
	
	 public Employee(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	} 

	public Employee(String name, int age, double salary, String dob) {
		
	this.name = name;
	this.age = age;
	this.salary = salary;
	this.dob = dob;
}
	

	 // AC : Emp. reg form:on basis of various parameters
	 // name , age 
	 // name , age , dob
	 // no employee registration >> no need to create blank employee info
					
	
	public static void main(String[] args) {
	
     // Employee e1 = new Employee();
     // Employee e2 = new Employee(10);
     // Employee e3 = new Employee(10 , "ram"); 
     // CRUD:
      
	  System.out.println("----------------------------");
		  //Create -- POST API
	  Employee e1 = new Employee("Abhi", 30); 
	      //Read -- GET API
	  System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.dob + " " + e1.gender);  		
	  e1.salary = 30.22;	
	     //UPdate -- PUT API
	  System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.dob + " " + e1.gender);  
	  e1.isActive = true;	
	     //Read -- GET API
	  System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.dob + " " + e1.gender +" "+e1.isActive);  
		
	  System.out.println("----------------------------");
	  
	  Employee e2 = new Employee("abhihek",28 , "05-06-1990");
	  System.out.println(e2.name + " " + e2.age + " " + e2.salary + " " + e2.dob + " " + e2.gender+" "+e2.isActive);  
	
	  System.out.println("----------------------------");
	  Employee e3 = new Employee("abahi", 28 , 30.44 , "05-06-1990" );
	  System.out.println(e3.name + " " + e3.age + " " + e3.salary);  
		
	  //no info - Undefined constructor
	  //Employee e4 = new Employee();
		
	  
	
		
		
		
		
		
		
		
		
	

	}

}


