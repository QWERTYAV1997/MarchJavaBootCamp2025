package ExceptionHandling;

public class Customer {
	
	public static int getMarks(String name) {
		
		System.out.println("customer name --"+name);
		//System.exit(1);
	
	
	if(name.equals("shubham")) {
		try {
			
			int i = 9/0;
			return 60;
		}
		catch(ArithmeticException e) {
			System.out.println("AE is coming..");
			return 70;
		}
		finally {
			System.out.println("finally block");
			//System.exit(1); //shutdown the JVM
			return 100;
		}
		//return 90;
	}
	else if (name.equals("peter")) {
		return 95;
	}
	else if (name.equals("Lisa")) {
		return 0;
	}
	else {
		System.out.println("Customer not found");
	    return -1;
	}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int m1= getMarks("shubham");
		System.out.println(m1);
	}

}
