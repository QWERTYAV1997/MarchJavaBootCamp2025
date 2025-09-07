package OOP_Inheritence;

//final class can not be parent class : preventing inheritance 

public  class car extends vehicle{
	
	final int speed = 100;

   public void start() {
	    System.out.println("car--start");
   }

   public void stop() {
		System.out.println("car--stop");
		
   }
   
   public void refuel() {
	   System.out.println("car--refuel");
		
   }
   
   @Override
   public void engine() {			
		System.out.println("car ENGINE");
	}

  //final method can not be overridden but can be inherited
  public void restart () {
	  System.out.println("car--restart");  
  }
  
  //Logo's and footers , Navigation bars 
  //can not be changed , hence same for all pages 
  
  //static method can not be overridden
  public static void billing () {
	  System.out.println("car--billing");  
  }

  //private method can not be overridden
  private void locking () {
	  System.out.println("car--locking");
  }
  
  //private method can be accessed inside public called encapsulation
  public void carlocking () {
	  locking();
  }
  
  

  




}
