package StaticMethod;

public class A {

	public static void main(String[] a) {
		System.out.println("A---------main");
		
		String test[] = {"chrome", "firefox" , "safari"};
		String rest[] = {"max","win","linux"};
       
        //calling B class main method 
		B.main(test);
		B.main(test,rest);
	}

}
