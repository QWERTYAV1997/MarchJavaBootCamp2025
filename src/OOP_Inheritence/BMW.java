package OOP_Inheritence;

public class BMW extends car { 
	
	int speed = 200;
	
	//BMW subclass of car class
	//Overridden method --Also Dynamic/Runtime polymorphism
	
	//1. When we have a method in parent class and same method in child class
	//a . With same name 
	//b . same no. of parameters 
	//c . same type of return
	//use @Override annotation for the overridden methods
	
	@Override
	public final void start() {
	    System.out.println("BMW car--push start");	
	   
   }
	
	@Override
        public void engine() {				
		System.out.println("BMW ENGINE");
	}
	
	public void autopark() {
	    System.out.println("BMW car--auto park feature");	
   }
	
	public void airbag() {
	    System.out.println("BMW car--airbag feature");	
   }
	
	public void myloading() {
	    
		truck tr = new truck();
		tr.truckload();
   }
	
	public static void billing () {
		  System.out.println("BMW-- billing");  
	  }

	//Private method can not be overridden
	public void locking () {
		  System.out.println("BMW-- locking");  
	  }

	
//static individual method : called method hiding can not be overridden
//	 public static void billing () {
//		  System.out.println("bmw-- billing");  
//	  }
	
	
}
