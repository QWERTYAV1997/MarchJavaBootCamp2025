package DataConversions;

public class Employee {

	public static void main(String[] args) {
		
		String x= "100";
		System.out.println(x+20);//10020
		
		//String to Integer
		int i = Integer.parseInt(x);//100
		System.out.println(i+20);//120
		
		String y = "200A";
		int j = Integer.parseInt(y.replace("A", ""));//200A20
		System.out.println(j+20);
		
		//String to Double
		String price = "12.33";
		System.out.println(price+20);
		
		double pr = Double.parseDouble(price);
		System.out.println(pr + 20);

		//Int to String 
		int finalamt = 1000;
		String 	amt = String.valueOf(finalamt);
		System.out.println(amt+20);
		
		//double to String
		double test = 12.33;
		String tr = String.valueOf(test);
		System.out.println(tr+20);
		
		//String to Boolean
		String remote = "true";
		if(Boolean.parseBoolean(remote)) {
			System.out.println("run my testcases");	
		}
		else {
			System.out.println("ignore my testcases");
		}
		
		//Boolean to string
		boolean flag = false ;
		//false --> "false"
		String fg = String.valueOf(flag);
		System.out.println(fg.length());
		
		//Primitive data type : with keywords
		//Integer Double Byte Short -->Wrapper classes 
		
		System.out.println(Long.MIN_VALUE);
		System.out.println(Long.MAX_VALUE);
		System.out.println(Byte.SIZE);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
