package ClassConcepts;

public class Car {

	//Non-static variable --Global variable 
	String name ;
	int price;
	String LicN;
	String model;  //Object never hold static variable
	static final int wheels = 4;  //Only static property of cars with Final data 
	
	public static void main(String[] args) {
		
		//static int i = 10; //Local variable can't be static
		
		Car c1 = new Car();    //Create instance/Object of class
		c1.name = "BMW";
		c1.price = 40;
	    c1.LicN = "ABC123";
		c1.model = "x1";
	 //   c1.wheels = 4;
	    
	    Car c2 = new Car();
		c2.name = "maruti";
		c2.price = 50;
	    c2.LicN = "BC123";
		c2.model = "x2";
	    //c2.wheels = 4;
	    
	    Car c3 = new Car();
		c3.name = "Audi";
		c3.price = 80;
	    c3.LicN = "A123";
		c3.model = "x3";
	   // c3.wheels = 4;
	    
	    //How to access static variable ?
	    //1.access directly : 
	    System.out.println(wheels);
	    System.out.println(c1.name);
	    
	    //2.Using class Name : BEST WAY
	    System.out.println(Car.wheels);
	    
	    //3.Object reference name
	    //System.out.println(c1.wheels); //Not recommended
	    
	    //Car.wheels = 6; //Anyone can manipulate wheels data :BUG
		
	    System.out.println(c1.name + " " +  c1.price+ " " + c1.LicN + " " +c1.model + " " + Car.wheels);
	    System.out.println(c2.name + " " +  c2.price+ " " + c2.LicN + " " +c2.model + " " + Car.wheels);
	    System.out.println(c3.name + " " +  c3.price+ " " + c3.LicN + " " +c3.model + " " + Car.wheels);

	   
		

	}

}
