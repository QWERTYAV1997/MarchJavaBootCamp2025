package ConstructorsConcepts;

public class car {
	
	String name ;
	int price ;
	String model;
	String licno;
	static final int wheel = 4;
	
	//java adds default constructor if not added from our end , so by JVM
	//AC : NAME
	//name , price 
	//name licno
	//name price , licno model
	//no car info --- no need to create object -- no default constructor is called 
	//no default constructor no need to supply anything
	
	public car(String name) {
		
		this.name = name;
	}
	
	public car(String name, int price, String model, String licno) {
		
		this.name = name;
		this.price = price;
		this.model = model;
		this.licno = licno;
	}

	public car(String name, int price, String model) {
	
		this.name = name;
		this.price = price;
		this.model = model;
	}

	public car(String name, int price) {
	
		this.name = name;
		this.price = price;
	}

	public static void main(String[] args) {
	
		car c1 = new car ("alto");
		car c2 = new car ("audi",  20 , "600");
		car c3 = new car ("Maruti",  30 , "800" , "YUYYY");
		
		//car c4 = new car();
		//--ERRROR As java will not create default constructor
		
		System.out.println(c1.name + c1.licno + c1.model + c1.price);
		c1.name = "suzuki";		
		c1.licno = "iyyyyy";
		System.out.println(c1.name + c1.licno + c1.model + c1.price);
		
		System.out.println(c2.name + c2.licno + c2.model + c2.price);
		System.out.println(c3.name + c3.licno + c3.model + c3.price);
		
		//Difference between functions vs constructor
		//function can have any name whereas constructor have class name 
		//function may or may not return but constructor never return 
		//Business logic not written in constructor whereas written in function
		//functions and constructor both can be overloaded
		//constructor is preventing to create unnecessary objects
		//constructor use to initialize instance variable via this keyword
		
		
		
		
	}


}
