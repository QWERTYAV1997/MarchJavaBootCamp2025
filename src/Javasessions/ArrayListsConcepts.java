package Javasessions;

import java.util.ArrayList;

public class ArrayListsConcepts {

	public static void main(String[] args) {
	
		//ArrayLists is default class with different methods 
		//Dynamic array and maintains the index order
		
		//Raw  type - Error means array list can accept anything
		ArrayList ar = new ArrayList();
		
		System.out.println(ar.size()); //size of array list
		ar.add(100);//0 location
		ar.add(200);//1 index
		ar.add(300);
		ar.add(400);
		ar.add(500);
		System.out.println(ar.size()); //size of array list above is = 6
		
		ar.add(12.33);
		System.out.println(ar.size());
		
//		ar.remove(5);
//		System.out.println(ar.size());
		
        //Print all values on console 		
        System.out.println(ar);	
        
        System.out.println(ar.get(0));
       //System.out.println(ar.get(6));  //Exception error - INDEXOB error
       //System.out.println(ar.get(-1));   //Exception error - INDEXOB error
        
        System.out.println("------------------------");
		//Iterate array lists using For Loop 
        
        for (int i=0;i<=ar.size()-1;i++) {
 
        	System.out.println(ar.get(i));
        }
        
        //Array list declare with Generics:<Datatype> 
        //a Non primitive data type acceptable
        //Used in Java to overcome Raw type error problem
        
        ArrayList<Integer> marksList = new ArrayList<Integer>();
        
        marksList.add(100);
        marksList.add(200);
        
        for(Integer e : marksList) {
        	System.out.println(e);
        }
       
        ArrayList<Byte> bList = new ArrayList<Byte>();  
        //All these enclosed diamond brackets are non-primitive classes 
        ArrayList<Short> sList = new ArrayList<Short>();
        
        System.out.println("------------------------");
        ArrayList<Double> dList = new ArrayList<Double>();
        
        dList.add(12.33);//0
        dList.add(23.44);//1
        dList.add(100.0);//2
        System.out.println(dList.size());
        System.out.println(dList);
        
        ArrayList<String> eList = new ArrayList<String>();
        eList.add("TOM");
        eList.add("DICK");
        eList.add("HARRY");
        
        System.out.println(eList.size());
        System.out.println(eList);
        
        System.out.println("------------------------");
        
        for (String e: eList) {
        	System.out.println(e);
        }
       
        System.out.println("------------------------");
        
        //employ data : name , age , salary , gender , isActive
        
        ArrayList<Object> empdataList = new ArrayList<Object>();       
        
        empdataList.add("Tom");
        empdataList.add(30);
        empdataList.add(30.33);
        empdataList.add('m');
        empdataList.add(true);
        
        System.out.println(empdataList.size());
        System.out.println(empdataList);
        
        System.out.println("------------------------");
        
        for(Object e :  empdataList) {
        	System.out.println(e);
        }
        
        System.out.println("------------------------");
        
        //Internal Mechanism of Array Lists 	
		

	}

}
