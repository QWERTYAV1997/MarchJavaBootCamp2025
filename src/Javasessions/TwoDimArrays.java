package Javasessions;

public class TwoDimArrays {

	public static void main(String[] args) {
		
		String data[][] = {
				{"macbook","macbook pro","apple","Instock","amazon"},
				{"iMac","ipad","apple","Instock",null},
				{"samson","monitor","samsung","Outstock",null},
				{"canon","DSLR","Canon","Instock",null},
		};
		
		System.out.println(data.length);
		System.out.println(data[3][3]);
		System.out.println(data[0][4]);
		
		data[0][1] = "macbook air";
		System.out.println("-------------------------------");
				
		for (int i=0; i<=3;i++) {
			for (int j=0; j<=4;j++) {
				System.out.print("["+data[i][j]+" "+"]"); 
			}
			System.out.println();
		}
		
		System.out.println("-------------------------------");
		
		//For Each Loop in 2-d arrays  - Assignment 
		String d[][] = {
				{"macbook","macbook pro","apple","Instock"},
				{"iMac","ipad","apple","Instock"},
				{"samson","monitor","samsung","Outstock"},
				{"canon","DSLR","Canon","Instock"},
		};
		
		String str = " ";		
		for (String row[] : d) {
			for (String y : row) {
				str = str + y;
			}
			System.out.println(str);
			
		}System.out.println();		
	    
		//For Each Loop in 2-d arrays Object Element try with that too - Assignment 
	}
	
	
}
