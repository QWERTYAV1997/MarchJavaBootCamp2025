package ExceptionHandling;

public class Testing {
	
	public void m1() {
		System.out.println("m1 method");
		m2();
	}
	
	public void m2() {
		
		System.out.println("m2 method");
		try { 
		m3();
		}catch (ArithmeticException e) {
			e.printStackTrace();
		}
	}
	
	public void m3() throws ArithmeticException {
		System.out.println("m3 method");
		int i = 9/0; //AE
	}
	
        //Caller method
	
	    public static void main(String[] args) {
		Testing obj = new Testing();
        
        //JVM will not handle hence exceptions is passed on each other 
        //Hence no BYE printed
		 
		 obj.m1();
		 System.out.println("Bye!!!!!!");
        
		//MAIN METHOD HANDLING EXCEPTION IS A BAD WAY OF WRITING PROGRAM
        //Stack : LIFO follows for exception methods 
        //down to up flow
	}

}
