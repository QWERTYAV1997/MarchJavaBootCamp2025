package MapConcept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapConcept {

	public static void main(String[] args) {
		
		//key-value pair:hashmap
		//HashMap is a class and a Non-order base collection
		//name:macbook
		//brand:apple
		//price:1000
		//Stock:Instock
		//available:true
		
//		HashMap<String , Object> dataMap = new HashMap<String , Object>();
//		
//		//It does not maintain any order
//		dataMap.put("name", "macbook");
//		dataMap.put("brand", "apple");
//		dataMap.put("stock", "Instocks");
//		dataMap.put("price", 1000);
//		dataMap.put("available", true);
//		
//		System.out.println("-------------------");
//
//		System.out.println(dataMap);
//		
//		int p1 = (Integer)dataMap.get("price");
//		System.out.println(p1);
//		
//		String v1 = (String)dataMap.get("name");
//		System.out.println(v1);
//		
//		boolean b1 = (Boolean) dataMap.get("available");
//		System.out.println(b1);
//		System.out.println("---------------------");
//		
//		
//		//Only one null key is allowed but n no. of null values are allowed 
//		HashMap<String , Object> studentMap = new HashMap<String , Object>();
//		studentMap.put("Tom" ,90);
//		studentMap.put("peter" ,40);
//		studentMap.put("Ravi" ,70);
//		studentMap.put("Pooja" ,60);
//		studentMap.put("Ravi" ,0);
//		studentMap.put(null , 10);
//		studentMap.put("revathy" , null );
//		studentMap.put("rev" , null );
//		studentMap.put("revy" , null );
//		studentMap.put(null , null );
//		
//		//Only one null key is allows 
//		studentMap.put(null , 100 );
//		
//		System.out.println(studentMap.get("Tom"));
//		System.out.println(studentMap.get("Pooja"));
//		System.out.println(studentMap.get("naveen"));//null
//		System.out.println(studentMap.get("Ravi"));
//		System.out.println(studentMap.get(null));
//		System.out.println(studentMap.get("revathy"));
//		System.out.println(studentMap.get("revy" ));
//		System.out.println(studentMap.get(null));
//		
//		System.out.println(studentMap);
//		//If key is null than always goes to First 
		
//		HashMap<String , String> EmpData = new HashMap<String , String>();
//		EmpData.put("naveen" , "QA");
//		EmpData.put("sonali" , "Dev");
//		EmpData.put("Sweta" , "Admin");
		
		System.out.println("---------------------");
		HashMap<String , Integer> userMap = new HashMap<String , Integer>();
		
		userMap.put("Tom", 100);
		userMap.put("sonali",200);
		userMap.put("ravi", 300);
		userMap.put("sweta", 400);
		userMap.put(null, 0);
		
		System.out.println(userMap);
		
		//It maintains the insertion order
		LinkedHashMap<String , Integer> userMap1 = new LinkedHashMap<String , Integer>();

		userMap1.put("Tom", 100);
		userMap1.put("sonali",200);
		userMap1.put("ravi", 300);
		userMap1.put("sweta", 400);
		userMap1.put(null, 0);
		
		System.out.println(userMap1);
	
		//Null Keys strictly not allowed in TreeMap
		TreeMap<String , Integer> userMap2 = new TreeMap<String , Integer>();

		userMap2.put("Tom", 100);
		userMap2.put("sonali",200);
		userMap2.put("ravi", 300);
		userMap2.put("Abhishek", 900);
		
		System.out.println(userMap2);
		
		Map<String , Integer> data = new HashMap<String , Integer>();
		data = new LinkedHashMap<String , Integer>();
		data = new TreeMap<String , Integer>();
		


		
		
		
		
		
		
	}

}
