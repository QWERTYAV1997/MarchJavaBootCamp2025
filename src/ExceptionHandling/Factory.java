package ExceptionHandling;

public class Factory {

	public static void main(String[] args) {
		
		String browser = "opera";
         
		switch (browser.toLowerCase()) {
        case "chrome": 
        	System.out.println("Launch chrome");
	    break;
        case "firefox": 
        	System.out.println("Launch firefox");
	    break;
        case "safari": 
        	System.out.println("Launch safari");
	    break;
        case "edge": 
        	System.out.println("Launch edge");
	    break;
        default: 
        	System.out.println("Pls pass the right browser");
        	throw new MyException("===INVALID BROWSER===");
	    
		} 
		  System.out.println("Enter URL.... ");
		  System.out.println("Find element.... ");
		  System.out.println("close browser.... ");
	    }

        }
