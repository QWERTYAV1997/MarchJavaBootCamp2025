package Javasessions;

import java.util.Arrays;

public class ArrayLiterals {

	public static void main(String[] args) {
		
		//ArrayLiterals is a static array but no. of elements known
		int num[] = {10 ,20 ,30 ,40 ,50, 60};
		
		//Array length = 5 , Li=0 , Hi=5
		//num[5]=60; //AIOB ERROR
		
		System.out.println(num[0]);
		System.out.println(num[4]);
		
		//System.out.println(num[5]);  //AIOB ERROR
		//System.out.println(num[-1]);
		
		//NEW KEYWORD
		int i[]= new int[10];
		i[0]=100;
		i[2]=200;
		i[3]=300;
		i[3]=300;
		i[4]=500;
		System.out.println(Arrays.toString(i));
		
		System.out.println("-------------");
		
		double salary[]=  {12.33 ,23.44,56.56};
		System.out.println(salary.length);
		
		String browser[] = {"chrome","edge","safari","Brave"};
        System.out.println(Arrays.toString(browser));
		System.out.println(browser.length);
		
		System.out.println("-------------");
		browser[0] = "chromium";
	    System.out.println(Arrays.toString(browser));
	    
	    
	    //For Each Loop 
		for(String e : browser) {
			System.out.println(e);
		}
		
		Object empData[] = {"tom",30,12.33,'m',false};
		System.out.println(Arrays.toString(empData));
		System.out.println(empData.length);
		
		//empData[5] = "odious"; 
		//dynamic value addition to a static array not possible
		//System.out.println(Arrays.toString(empData)); //throws error
		
		empData[4] = true;
		empData[0] = "Tom hilfiger";
		System.out.println(Arrays.toString(empData));
		
		System.out.println("-------------");
		//For Each Loop 
		for(Object e : empData ) {
			System.out.println(e);
		}
	
		//So for Array literals we already knew values
		//for new keyword we are not aware about values
		System.out.println("-------------");
		for (int p=0;p<empData.length;p++) {
			System.out.println(empData[p]);
		}
		System.out.println();
		
		//Program to print array in reverse order 
		
		int n[] = {10,20,30,40,50};
		
		System.out.println("-------------");
		for (int k=n.length-1;k>=0;k--) {
			System.out.println(n[k]);
			
		}
		
		System.out.println("-------------");
		Object eData[] = {"tom",30,12.33,'m',false};	
		eData[0] = "Tom hilfiger";
		for (int q=eData.length-1;q>=0;q--) {
			System.out.println(eData[q]);
			
		}
		
		System.out.println("-------------");
		String sites[] = {"chrome","edge","safari","Brave"};
		for (int l=sites.length-1;l>=0;l--) {
			System.out.println(sites[l]);
			
		}
		
		//Can Reverse Possible for each loop ??????????????
		
//		System.out.println("-------------");
//		int count = n.length-1;
//		for(int e : n) {
//			System.out.println(n[count]);
//			count--;
//		}
		
		System.out.println("-------------");
		int count = n.length-1;
		for(int e : n) {
			e=count;
			System.out.println(n[e]);
			count--;
		}
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
