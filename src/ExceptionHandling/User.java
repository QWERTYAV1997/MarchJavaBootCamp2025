package ExceptionHandling;

public class User {

	public static void main(String[] args) {
		
//		try {
//			int i = 9/0;
//			System.out.println("hello world");
//		}
//		catch (ArithmeticException e) {
//			System.out.println("AE is coming");
//			e.printStackTrace();
//		}
////		finally {//always will be executed irrespective of any exception
//			System.out.println("im in finally block");
//		}
		
		System.out.println("---------");
		
		try {
			int p = 10/0;
		}
        finally {
			System.out.println("im in 2nd finally block");

        }
		System.out.println("bye!!!!");
 
		//VALID: Try>>catch>>finally
		//VALID : try>>finally
		//INVALID : catch>>finally
		
		
		
		
	}

}
