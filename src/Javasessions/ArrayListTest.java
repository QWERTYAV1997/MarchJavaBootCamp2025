package Javasessions;

import java.util.ArrayList;

public class ArrayListTest {

	public static void main(String[] args) {
		
		
     ArrayList<Integer> marksList = new ArrayList<Integer>();
     
     System.out.println(marksList.size());   
     
        marksList.add(100);
        marksList.add(200);
		
     ArrayList<String> eList = new ArrayList<String>();
        
        eList.add("TOM");
        eList.add("DICK");
        eList.add("HARRY");
		
     ArrayList<String> mList = new ArrayList<String>(20);	
        //20 is your virtual capacity and PC = 0
        //after filled vc = 0 and pc = 20;
        //LF=PC/2 =>10
     
     System.out.println("------------------------");
     
     ArrayList<String> sList = new ArrayList<String>();
     sList.add("TOM");
     sList.add("DICK");
     sList.add("HARRY");
     sList.add("HAY");
     sList.add("YOAP");
     sList.add("APA");
     
//     System.out.println(sList.size());
//     System.out.println(sList); 
//     sList.remove(2);
//     System.out.println(sList);
//     System.out.println(sList.size());
//		
//     sList.remove("HARRY");
//     System.out.println(sList);
//     System.out.println(sList.size());	
//		
	   sList.set(0, "DICK");
	   System.out.println(sList);
       System.out.println(sList.size());
		
       sList.add(0, "ABHI");
       System.out.println(sList);
       System.out.println(sList.size());
		
       ArrayList<Integer> seList = new ArrayList<Integer>(20);
       seList.add(1);
       seList.add(2);
       seList.add(3);
       seList.add(4);//index 3 removed as per remove command without type cast
       seList.add(5);
       seList.add(6);
       
//       seList.remove(3);
//       System.out.println(seList);
       
       seList.remove((Integer)2);  
       System.out.println(seList);
		

	}

}
