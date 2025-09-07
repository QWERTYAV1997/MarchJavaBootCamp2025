package Javasessions;

public class IfElseConcept {

	public static void main(String[] args) {

    int a = 10;
    int b = 20;
    System.out.println(a>b);
	//	
    if (a>b){
    	System.out.println("hii");	
            }
    else {
    	System.out.println("hello");
         }
    // 
   if(false){
    	System.out.println("selenium");	
            }
    else {
    	System.out.println("Bye");    ////Dead Code Question
    }
    
   //
   boolean flag = true;
   if(flag){
   	System.out.println("cypress");	
   }
   else {
   	System.out.println("Bye!!!");  
   }
   //
   if (10>5) {
        System.out.println("Testing");		
	}else 
	{
		System.out.println("automation");	  ///Dead Code Question
	}
	
   System.out.println("---------------------------");
   
	int num = 120;
	if (num>=90)   //Nested IF 
	{   System.out.println("grade A");
		if (num>+95) {
			System.out.println("Eligible for scholarship");
			if (num == 100) {
				System.out.println("Upgrade to A++");
	}
			else {
				System.out.println("wrong marks");
			}
	}
	}
	else 
		{
		System.out.println("you are not eligible for fee waiver");
		if (num<=80) {
			System.out.println("Grade b");
			if (num<=60) {
				System.out.println("grade C");
				if (num<=30)
				{
					System.out.println("FAIL!!");
				}
				
	                     }	
	          }	
		else
		{
			System.out.println("You are eligible for Scholarship with 50%");
		}
	}
	
	   System.out.println("---------------------------");  
	   String browser = "chrome";
	   
	   if (browser.equals("chrome")){
		   System.out.println("Launch chrome browser");
	   }
	   if (browser.equals("firefox")){
		   System.out.println("Launch firefox browser");
	   }
	   if (browser.equals("edge")){
		   System.out.println("Launch edge browser");
	   }
	   if (browser.equals("safari")){
		   System.out.println("Launch safari browser");
	   }
	   else 
	   {
			   System.out.println("pass the right browser");
	   }
	   		
	   
	   //If-Else if -- But will be having major performance issues 
	   
//	   String browser = "edge";
//
//	   if (browser.equals("chrome"))
//	   {
//		   System.out.println("Launch chrome browser");
//	   }
//	   else if (browser.equals("firefox"))
//	   {
//		   System.out.println("Launch firefox browser");
//	   }
//	   else if (browser.equals("edge"))
//	   {
//		   System.out.println("Launch edge browser");
//	   }
//	   else if (browser.equals("safari"))
//	   {
//		   System.out.println("Launch safari browser");
//	   }
//	   
//	   // SWITCH CASE statement to improves IF else performance
	   
	
	}	
}
