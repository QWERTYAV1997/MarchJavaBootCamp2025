package Javasessions;

public class MathOperators {

	public static void main(String[] args) 
	{
		System.out.println(10/2);
		System.out.println(9/2); //4
		System.out.println(9.0/2.0); //4.5
		System.out.println(9/2.0); //4.5
		// System.out.println(9/0);     //Java Gives Exception
		System.out.println(0/2.0); 
		//System.out.println(0/0);     //Java Gives Exception
		System.out.println(9.0/0);     //java gives Infinity In this case only only for Floating no.
		System.out.println(9.0f/2.0); 
		System.out.println(9.2f/0);    //java gives Infinity
		System.out.println(9/0.0);     //java gives Infinity
		System.out.println(9.0/0.0);   //java gives Infinity
		System.out.println(0.0/0);     //java gives NAN
		System.out.println(0/0.0); 	   //java gives NAN
		System.out.println(0.0/0.0);   //java gives NAN
		System.out.println(0.0f/0.0f); //java gives NAN
		System.out.println(9%2);       //java gives remainder
		System.out.println((byte)20/0);//java gives NAN
	}
}
