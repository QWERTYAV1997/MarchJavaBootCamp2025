package Javasessions;

public class ANDORoperators {

	public static void main(String[] args) {
		
		//AND & , && --> short circuit operator as well
		//OR | ||
		
		boolean c1  =true;
		boolean c2  =true;
		boolean c3  =false;
		boolean c4  =true;
		
		if (c1 & c2 & c3 & c4) { //Execute complete statement , false result bad performance 
			
			System.out.println("hello selenium");
		} else {
			System.out.println("bye selenium");
		}
		
		System.out.println("---------------------");
			
        if (c1 && c2 && c3 && c4) { //find false result if sees first false , Good performance
            System.out.println("hello java");
		}
		else {
			System.out.println("bye java");
		} 
		
        System.out.println("---------------------");
        
        if (c1 | c2 | c3 | c4) { //No short circuit
            System.out.println("hello python");
		}
		else {
			System.out.println("bye python");
		}
        
        System.out.println("---------------------");
        
        if (c1 || c2 || c3 || c4) { //No short circuit
            System.out.println("hello abhi");
		}
		else {
			System.out.println("bye abhi");
		}
        System.out.println("---------------------");
        
		//Interview  Question 
        //3 variables with 3 different values 
        //find max value
        int a = 100;
        short b = 30000;
        long c = 10000000l;
        
        if (a>b && a>c)
        {
        	System.out.println("a is greatest");	
        }
        else if (b>c)
        {
        	System.out.println("b is greatest");
        }
        else {
        	System.out.println("c is greatest");
        }
        	
        //assignment with 4 statements 
        //PENDING  - - assignment with 3 statements having numbers may be equal as well
        
        System.out.println("---------------------");
        
        int p = 200;
        int q = 300;
        int r = 400;
        int s = 5000;
        
        if (p>q && p>r && p>s){
        	System.out.println("p is greatest");
        }        
        else if (q>r && q>s){
        System.out.println("q is greatest");
    	}  
        else if (r>s) {
        	System.out.println("r is greatest");
        }       
        else {
        	System.out.println("s is greatest");
        }
		
		//USE CASES of Switch cases 
        // CROSS BROWSER 
        //CROSS OS 
        //MULTI ENV
        //MULTI USER - RBAC
        //Admin , seller , partner etc e-com
        //Payment methods 
        //Booking type 
		
		
		

	}

}
