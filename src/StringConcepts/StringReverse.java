package StringConcepts;

public class StringReverse {

	public static String reverse(String str) {
		
		int len;
		//null check
		try {
	     len = str.length();
		}
		//length 0 check
		
		catch (NullPointerException e ){
			return str;
		}
		
		if (len == 0) {
			return str;
		}
		
		//length 1 check
		if (len == 1) {
			return str;
		}
		
		String rev = "";
		for (int i=len-1;i>=0;i--) {
			rev = rev + str.charAt(i);
		}
		 return rev;		
	}
	
	public static void main(String[] args) {
		
		//test cases : with test data :
		String s1 = reverse("Selenium");
		System.out.println(s1);
		
		s1 =  reverse("testing");
		System.out.println(s1); 
		
		s1 =  reverse("t");
		System.out.println(s1); 
		
		s1 =  reverse("123");
		System.out.println(s1); 
		
		s1 =  reverse("");
		System.out.println(s1); 
		
		s1 =  reverse(null);
		System.out.println(s1);
		
		s1 =  reverse(" ");
		System.out.println(s1);
		
		
		
		
		
		
		
		

	}

}
