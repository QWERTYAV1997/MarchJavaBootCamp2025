package StringConcepts;

public class StringBuilderBuffer {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("selenium");
		
		System.out.println(sb);
		sb = sb.append("automation");
		System.out.println(sb);
		
		System.out.println("-----------------------");

		StringBuffer sf = new StringBuffer("playwright");
		System.out.println(sf);
		sf = sf.append("automation");
		System.out.println(sf);
		
		System.out.println("-----------------------");
		
		String s = "My automation";
		s.concat("with selenium"); 
		//not printed due to immutable
		System.out.println(s);
		
		System.out.println("-----------------------");
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
