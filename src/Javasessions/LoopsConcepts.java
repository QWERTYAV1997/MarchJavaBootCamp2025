package Javasessions;

public class LoopsConcepts {

	public static void main(String[] args) {
		
		//While Loop 
		int i = 1;
		
		while(i<=50) {
			System.out.println(i);	
		    i=i+1; //no matter whether ++i or i++
		    break; //Break used only on loop not on conditions as conditions can't be break
		    }
		
		    //Not a good use case
//		    while(true) {
//			System.out.println("welcome to TajX");
//			break;
//		    }
		    //System.out.println("hello world"); //unreachable code
		
		      System.out.println("------------------");
		
		int t = 1;
		while (t<=10) {
			System.out.println(t); //1
			if (t==5)
			{System.out.println("Hii");    // Break the loop
			break;
			//System.out.println("hello"); //unreachable code
			}
			t++;                   //2 
			//System.out.println("bye");  //unreachable code
			} 
          	System.out.println("------------------");
		
//	        int r = 1;
//	        while(r<=100) {
//	    	System.out.println(r);
//	    	if (r%5==0) {
//	    		System.out.println("--No. divisible by 5");	    		
//	    	} r++;
//	        }
	        System.out.println("------------------");
	    
	    int num = 1;
	    while(num<=100) {
	    	if(num%2==0) {
	    		System.out.println(num + " Is an even number");
	    	}
	    	else {
	    		System.out.println(num + " Is an odd number");
	    	}num++;
	        }
	            System.out.println("------------------");
	            
	            byte total = 1;
	            while(total<=5) {
	            	System.out.println(total);
	            	total++;
	            }
	            System.out.println("------------------");
	            
	            double index = 1.1;
	            while(index<=5.5) {
	            	System.out.println(index);  //1.1 1.2 ........5.1 Frequent Usage
	            	index++;
	            }
	           System.out.println("-------------------");
	           
	           //Interview Question - Print alphabets on the console 
	           
	           char ch = 'a';
	           while(ch<='z') {
	        	   System.out.println(ch);
	        	   ch++;
	           }
	           System.out.println("-------------------");
	           
	           //Interview Question - Print ASCII Table on the console 
	           
	           char chr = 'a';
	           while(chr<='z') {
	        	   System.out.println(chr+" = "+(byte)chr);
	        	   chr++;
	           }
	           System.out.println("-------------------");
	           
	         //Interview Question - Print A-Z on the console 
	           
	           char c = 'A';
	           while(c<='Z') {
	        	   System.out.println(c);
	        	   c++;
	           }
	           System.out.println("-------------------"); 
	           
	           //FOR LOOPS CONCEPTS 
	           
	           for (int k=1;k<=10;k++) {
	        	   System.out.println(k);
	           }
	           System.out.println("-------------------"); 
	           
	           //OR CAN WRITE THIS WAY But not much readable
	           
	           int k=1;
	           for (;k<=10;) {
	        	   System.out.println(k);
	        	   k++;
	           };
	           System.out.println("-------------------"); 
	           
	           for (int k1=1;k1<=10;) {
	        	   System.out.println(k1);
	        	   k1++;
	           };
	           
	           
//------------->Unreachable Code             
//	           for (;false;) { 
//	           System.out.println("Hello!");
//	           }  
//	        	
	           System.out.println("---------------");
	           
	           for (int m=1;m<=10;m++) {
	        	   if(m%2==0) {
	        		   System.out.println(m);	        		   
	        	   }
	           }
	           System.out.println("---------------");
	           
	           for(ch='A';ch<='Z';ch++) {
	        	   System.out.println(ch);
	           }
	           
	           
	           //Use cases for While loop - No of iteration not fixed
	           //when infinite scrolling for the app's
	           //Calendar : 
	           //Web-page pagination
	           //wait for page loading elements
	           
	           //Use cases - for loop  -No. of iterations are fixed 
	           //with array array-lists
	           //month drop down 
	           //days drop down 
	           //menu handling's 
	           //no. of footers 
	           
	           System.out.println("---------------");
	           
	           for(int u=10;u>=1;u--) {
	        	   System.out.println(u); 
	        	   //Reverse digits
	           }
	
	           System.out.println("---------------");
	          
	           int e=10;
	           while(e>=-10) {
	        	  System.out.println(e);
	        	  e--;
	        	//Reverse digits
	          };
	          System.out.println("---------------");
	          
	          int x=10;
	          do {
	        	  System.out.println(x);
	        	  x--;
	        	//Reverse digits
	          }while(x>=1);
	          
               System.out.println("---------------");
	          
	          int y=1;
	          do {
	        	  ++y;                   
	        	  System.out.println(y);  
	          }while(y<=10);
	          
	          System.out.println("---------------");
	          
	          int z=1;
	          do {                   
	        	  System.out.println(z);  
	        	  z++;
	        	  if(z==5) {
	        		  System.out.println("Hello!");
	        		  break;
	        	  }
	          }while(z<=10);
	          
	          System.out.println("---------------");
	          
	          
	          
	          
	           
	           
	           
	           
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}
	

}
