package OOP_Inheritence;


public class testcar {
	

	   public static void main (String[]args) {
	
		   BMW b = new BMW();
		   
		   ///all are inherited methods 
		   
		   b.start();    //overridden method
		   b.stop();     //inherited methods
		   b.refuel();   //inherited methods
		   b.autopark(); //individual method
		   System.out.println(b.speed);
		   b.speed = 400;
		   
		   b.engine();
		   b.myloading();
		   b.restart();
		   BMW.billing();  //Parent class static method can be called using child class name
		   car.billing();
		   b.carlocking();
		  
		   System.out.println("---------------");
		   
		   car c  = new car();
		   c.start();
		   c.refuel();
		   c.stop();
		   System.out.println(c.speed);
		   c.engine();

		   c.carlocking();
		   
		   System.out.println("---------------");
	       audi au = new audi();
		   au.start();
		   au.refuel();
		   au.theftsafety();
		   au.engine();
		 
		   
		   //Not excess its sibling BMW method
		   //au.autopark();	
		   System.out.println("---------------");
		   
		   car c1 = new BMW();
		   
		   //OBJECT OF CHILD CLASS referred by parent class reference variable
		   //TOP/UP CASTING
		  
		   c1.start();  //BMW Overridden method called
		   c1.stop();
		   c1.refuel();
		   
		   // can't access autoParking since reference type failed here   
		   // can't access this since it fails REFERENCE TYPE CHECK   
		   // c1.autopark();
		   
		   //down casting
		   //parent class object can be refered by child class ref cariable ??
		   
		   // BMW b1 = new car(); --WRONG way Every car is not BMW
		   
		   //BMW b1 = (BMW) new car(); //Class cast exception during RUNTIME
		   
		   
		   
	   }

}
