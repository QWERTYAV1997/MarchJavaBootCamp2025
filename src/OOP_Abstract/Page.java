package OOP_Abstract;

   //can not create object of extract class 
   //in interface methods are by default abstract in nature 
   //With WEBDRIVER we follow Interface Approach 

public abstract class Page {
	
	int price =10;

	//abstract + non abstract methods -- partial abstraction
	//only abstract methods -- 100% abstraction
	//no abstract methods -- 0% abstraction 
	
	public Page() {                      //MANDATORY TO DEFINE IT
		System.out.println("Page--default constructor");	
	}
		
	public Page(int a) {
		System.out.println("Page--one param constructor"+a);	
	}
	

	public Page(int a,int b) {
		System.out.println("LP -- two param constructor"+a+b);
	}
	
	
	public abstract void title ();
	public abstract void url ();	
		
	public final void displaylogo() {
		System.out.println("Page--logo");	
	}

	public void defaulttime() {
		System.out.println("Page--loading time is 10 sec.");	
	}
	
	public static void footers() {
		System.out.println("Page--footers");	
	}
	
	
}
