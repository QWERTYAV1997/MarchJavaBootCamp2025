package FunctionsConcept;

public class Browser {
	
	//AC: WAF TO LAUNCH THE BROWSER
	//INPUT : BROWSER NAME AND LAUNCH IT 
	//RETURN : BOOLEAN 
	//BROWSER NOT FOUND RETURN FALSE
	
	public boolean launchBrowser(String browserName) {
		
		System.out.println("trying to launch browser : "+ browserName);
	    boolean isLaunched = true;
	
	switch (browserName.toLowerCase().trim()) {
	
	case "chrome ": 
		System.out.println("Chrome is launched"); 
		return true;
	case "brave ": 
		System.out.println("Brave is launched"); 
		return true;
	case "edge ": 
		System.out.println("edge is launched"); 
		return true;
	case "firefox": 
		System.out.println("firefox is launched"); 
		return true;
	case "safari": 
		System.out.println("safari is launched"); 
		return true;
    default : 
    	System.out.println("Browser is not found pls pass the right browser"); 
    	isLaunched = false;
    	return false;
	}
	
//	public boolean launchMyBrowser(String browserNames) {
//	
//    switch (browserNames.toLowerCase().trim()) {
//	
//	case "chrome ": 
//		System.out.println("Chrome is launched"); 
//		break;
//	case "brave ": 
//		System.out.println("Brave is launched"); 
//		break;;
//	case "edge ": 
//		System.out.println("edge is launched"); 
//		break;;
//	case "firefox": 
//		System.out.println("firefox is launched"); 
//		break;;
//	case "safari": 
//		System.out.println("safari is launched"); 
//		break;;
//    default : 
//    	System.out.println("Browser is not found pls pass the right browser"); 
//    isLaunched= false;
//    	break;
//    	
//	}
//    return isLaunched;
    }

	public static void main(String[] args) {
	    
	   Browser obj = new Browser();
	   boolean flag = obj.launchBrowser("safari");  //Calling a function by passing a value 
	   System.out.println(flag);
	   
	   if (flag) {
		   System.out.println("enter app URL : ");
	   }
	   System.out.println("----------------------");
	   boolean t = obj.launchBrowser("OPERA");
	   
	   if (t = true) {
	   System.out.println("enter the URL....");
	   } 
	}

}
