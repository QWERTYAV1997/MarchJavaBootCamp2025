package Javasessions;

public class StringConcat {

	public static void main(String[] args) {
		
		int a = 100;
		int b = 200;
		
		String x ="hello";
		String y = "selenium";
		System.out.println(a+b);
		System.out.println(a+x);
		System.out.println(y+x);	   //+ behaves here as concatenator
		System.out.println(a+b+x+y);   //300helloselenium
		System.out.println(x+y+a+b);   //helloselenium100200
		System.out.println(x+y+(a+b)); //helloselenium300
		
		double c = 12.33;
		double d = 22.33;
	    System.out.println(c+d+x+y+(a+b));
	    
	    float f1 = 11.2f;
	    float f2 = 32.3f;
	    System.out.println(x+y+f1+f2); 
	    System.out.println("total f1 is " +f1);
	    
	    
	}

}
