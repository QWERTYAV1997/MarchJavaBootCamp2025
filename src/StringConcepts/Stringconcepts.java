package StringConcepts;

public class Stringconcepts {

	public static void main(String[] args) {
		
		//String literal
		String st = "selenium";
		String s2 = "selenium"; 
		//one value two references
		
		//new : 
		String s1 = new String("testing"); 
		//two objects created 1 in heap(object) and other in SCP
		//SCP : String  Constant pool : only for string. 
		//Garbage collector is applicable on SCP also.

		String s3 = "testing";
		String s4 = "testing";
		
		System.out.println(s3==s4); 
		//True
		System.out.println(s3==s1); 
		//False (Checks References)
		
		System.out.println(s3.equals(s1));
		System.out.println(s3.equals(s4));
		//True .equals (Checks contents)
		
		String name = new String ("Tom");///heap-1 , SCP-1 = 2
		String n1 = "tom" ; //0 object created
		
		String p1 = "cypress";
		String p2 = "cypress";
		String p3 = "cypress";
		String p4 = "cypress";
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
