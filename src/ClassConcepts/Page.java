package ClassConcepts;

public class Page {
	
	String title;
	String URL;
	static String baseUrl;
	int loadingTime ; 
	static final String logo = "nav.png";
	static final String footer = "help";

	public static void main(String[] args) {
		
		int bill = 200;
		final int days = 7;
		
		Page p1 = new Page();
		
		Page.baseUrl = "https://thinksys.myworkmyday.com";
		System.out.println(Page.baseUrl);
		
		//QA:
		Page.baseUrl = "https://qa.thinksys.myworkmyday.com";
		System.out.println(Page.baseUrl);
		
		//Stage:
		Page.baseUrl = "https://stage.thinksys.myworkmyday.com";
		System.out.println(Page.baseUrl);
		
		//OMS:
		Page.baseUrl = "https://thinksys.oms.com";
		System.out.println(Page.baseUrl);
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
