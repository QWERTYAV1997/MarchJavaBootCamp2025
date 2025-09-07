package Javasessions;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		
		  String browser = " Chrome ";
		  
		  switch (browser.toLowerCase().trim()) {
		  case "chrome": System.out.println("Launch chrome browser");
		        int a=30;
		        int b=20;
		        if (a>b)
		        {System.out.println(0.1+0.2);} //Best Interview Question  
		        break;
		        
		  case "firefox": System.out.println("Launch firerfox");
		        break;
		  case "edge": System.out.println("Launch edge");
		        break;
		  case "safari": System.out.println("Launch safari");
		        break;	        
          default : System.out.println ("Pls pass right browser");
		        break;	        
          case "brave": System.out.println("Launch brave");
		        break;
		}
		  System.out.println("--------------------------");
		  
		int days = 1;
		//1 to 100  
        // allowed in switch byte , char , short , integer 
		//Not allowed long , boolean , float , String
		  
		switch (days) 
		{
		case 1:System.out.println("Monday");
	    break;
		case 2:System.out.println("Tuesday");
		break;
		case 3:System.out.println("Wednesday");
		break;
		case 4:System.out.println("Thursday");
		break;
		case 5:System.out.println("Friday");
		break;
		case 6:System.out.println("Saturday");
		break;
		case 7:System.out.println("Sunday");
		break;
		
        default:
        	
	    break;
	    
		}
		
		System.out.println("---------------------");
		
		char ch = 'D';
		//string to char 
		String alpha = String.valueOf(ch);
		
		switch (alpha.toLowerCase()) {
		case "a": System.out.println(ch  +  " is a vowel");
		break;
		case "e": System.out.println(ch  +  " is a vowel");
		break;
		case "i": System.out.println(ch  +  " is a vowel");
		break;
		case "o": System.out.println(ch  +  " is a vowel");
		break;
		case "u": System.out.println(ch  +  " is a vowel");
		break;
		default:  System.out.println(ch  +  " is a consonant");
		break;
		}
		  
		System.out.println("---------------------"); 
		
		char th = 'b';  
		//ASCII Value concept
		switch (th) {
		case 97 : System.out.println("hii");
			break;
		default:
			break;
		}
		  
		int p = 1 ;	
		
		switch (p) {
		case 1: System.out.println(" Pay by Internet Banking");
		break;
		case 2: System.out.println(" Pay by CC");
		break;
		case 3: System.out.println(" Pay by Debit card");
		break;
		case 4: System.out.println(" Pay by cash");
		break;
		}
		  
	  
		   
	}

}
