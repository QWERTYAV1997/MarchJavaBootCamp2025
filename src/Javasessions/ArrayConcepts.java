package Javasessions;

import java.util.Arrays;

public class ArrayConcepts {

	public static void main(String[] args) {
		
     //arrays : 
     //a collection / data structure : which holds similar types of values 
     //declaration - 
	 //1.Using new keyword : always provide size
		
	 //Limitations of array :  
	 //1.Arrays size is fixed as static array-footers on page , Month, menu , days size
	 //2.Footers on page as fixed and size is fixed 
     //3.To overcome static issue we use Dynamic arrays and store only similar type of family data -Use GNERICS To overcome it 
	 //Use Object array as Object is a Super class of all classes in java buy default
		
	
		int i[]= new int[5];  //Length of array = Hi+1 (Highest index)

		//i[-1] = 400; //AIOB
		i[0] = 10;             //lowest index  = 0
		i[1] = 20;
		i[2] = 30;
		i[3] = 40;
		i[4] = 50;
		//i[5] = 60; //AIOB ERROR 

		System.out.println(i.length);
		System.out.println("Li= "+0);
		System.out.println("Hi= "+(i.length-1));
		
		System.out.println(i[0]);
		System.out.println("----------------------------------");
		//System.out.println(i[5]);      //AIOB ERROR 
		
		//No Negative Indexing In Java 
		//System.out.println(i[-1]);   //AIOB ERROR //A runtime exception 
	
		int p[]= new int[50];
		p[0]=100;
		p[3]=200;  
		
		System.out.println(p[0]);
		System.out.println(p[1]); //0
		System.out.println(p[2]); //0
		System.out.println(p[3]);
		
		System.out.println("----------------------------------");
		//To Print all values of Array : For loop
		//INDEX LOOP
		
		for(int k=0;k<i.length;k++) {   //way-1
			System.out.println(i[k]);
	
		}
		System.out.println("----------------------------------");
		//FOR EACH LOOP - ENHANCED FOR LOOP
		
		for (int e : i) {    //e got to i and print i values   //Way - 2
			System.out.println(e);  //not able to print reverse and 
			//always start from 0th location
		}
		System.out.println("----------------------------------");
		System.out.println(i); //memo address gets  printed - [I@3cbbc1e0		
		System.out.println(Arrays.toString(i)); //WAY -3 - [10, 20, 30, 40, 50]
		
		System.out.println(p[0]);
		System.out.println(p[1]); //0
		System.out.println(p[2]); //0
		System.out.println(p[3]);
		
		System.out.println(Arrays.toString(p));
		
		byte b[]  =new byte[2];  //0 to 1
		System.out.println(Arrays.toString(p));
		b[0] = 5;
		b[1] = 10;
		System.out.println(Arrays.toString(p));
		
		double d[] =new double[3];
		d[0] = 50.7;
		d[1] = 10.10;
		d[2] = 5.3;
		System.out.println(Arrays.toString(d));
		
		for (double e : d) {
			System.out.println(e);	
		}
		
		float f[] =new float[2];
		f[0]= 10.22f;
		f[1]=1234.9990f;
		System.out.println(Arrays.toString(f));
		
		System.out.println(f[0]+f[1]); 
		
		char c[] = new char[4];
		c[0]='a';
		c[1]='B';
		//c[2]='0'; Default value blank
	    c[3]='9';
	    System.out.println(Arrays.toString(c));
	    
	    for (char e : c) {
	    	 System.out.print(" "+e);	
	    }
		
	    System.out.println("----------------------------------");
	    
	    String browser [] = new String[4];
	    browser [0]= "chrome";
	    browser [1]="safari";
        browser [2]="edge";
	    System.out.println(Arrays.toString(browser));
	    System.out.println(browser.length);
		
		//for : index loop
	    System.out.println("----------------------------------");
	    
	    for (int k=0;k<=browser.length-1;k++) {
	    	System.out.println(browser[k]);
	    }
		
	    System.out.println("----------------------------------");
	  //for : each loop
	    for (String e : browser) {
	    	System.out.println(e);
	    	if (e.equals("edge")) {
	    		System.out.println("Launch edge browser");
	    		break;
	    	}
	    	
	    }
	    System.out.println("----------------------------------");
	    
	    Object empdata[] = new Object [2];
	 
	    empdata[0] = "sweta";
	    empdata[1] = "30";
	    System.out.println(Arrays.toString(empdata));	
		
	}

}
