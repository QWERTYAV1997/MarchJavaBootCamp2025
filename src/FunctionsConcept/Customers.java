package FunctionsConcept;

import java.util.ArrayList;

public class Customers {

	public ArrayList<String> getProductList(String name) 
	{	
		System.out.println("Get product lists for the customer :"+ name);
		
		ArrayList<String> productList = new ArrayList<String>(); 	//pc = 0	size lists is 0	
		if (name.equals("Ramya")) {
			
			productList.add("imac");
			productList.add("ipad");
			productList.add("iphone");
			productList.add("Mackbook");
			
	    }
		else if (name.equals("sweta")) {
			productList.add("samsung");
			productList.add("MI");
			
		}
		else if (name.equals("abhi")) {
			productList.add("grinder");
			
		}
		else {
			System.out.println("Customer not found");
			
		}	
		return productList;
		
		}
		
		
		
	
	public static void main(String[] args) {
		
		Customers c1 = new Customers();
		ArrayList<String> prlist = c1.getProductList("navein");
		System.out.println(prlist);
		System.out.println(prlist.size());
	}

}
