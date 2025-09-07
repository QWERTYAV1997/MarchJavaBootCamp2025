package FunctionsConcept;

import java.util.Arrays;

public class MethodsConcepts {
	
//  Can't create a function inside a function (nested function)
//  but can call a function from another function : Call by value or Call by reference
//  functions are parallel to each other
//  functions can return only one value
//--------------------------------------------	
//	public void tester() {
//	public void dev() {		
//		}
//	}
//--------------------------------------------	

	public int calcusalary(int basesal , int bonus ,  int tax , boolean isApplicable , int perfbonus) {
		int finalsal = basesal+bonus+tax;
		
		if (isApplicable) {
		 finalsal = finalsal+perfbonus-tax;	
		}
		return  finalsal;
	}
	
	public String[] getProductList() {
		String product[] = {"macbook", "imac"};
		return product;
	}
	
	public static void main(String[] args) {
		
	    MethodsConcepts obj = new MethodsConcepts(); 
	    
	    //sweta
		int salary = obj.calcusalary(1000,500,50,true, 40);
		System.out.println(salary);
		
		//ramya
		int salari = obj.calcusalary(4500,500,50,false, 0);
		System.out.println(salari);		
		
		System.out.println("--------------------------");
		String pr[] = obj.getProductList();
		System.out.println(pr.length);  //Static array
		System.out.println(Arrays.toString(pr));//for array list .size for length
		
	}

}
