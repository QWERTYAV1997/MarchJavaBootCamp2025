package ExceptionHandling;

public class Calculator {
	
	public static void div(int a , int b) {
		
		try {
		int c = a / b;
		System.out.println(c);
		}
		catch (ArithmeticException e) {
			System.out.println(" b is 0 hence AE is coming ");
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) {		
		
		//div(10,2);
		div(10,0);
		
		System.out.println("bye!!!!!!!!!");
		
		
	}

}
