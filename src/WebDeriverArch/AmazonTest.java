package WebDeriverArch;

public class AmazonTest {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//TopCasting 
        //WebDriver driver  = new ChromeDriver();
		
		String browser = "Edge";
		switch (browser) {
		case "Chrome":
			driver = new ChromeDriver();
			break;		
        case "Firefox":
        	driver = new FirefoxDriver();
			break;		
           case "Edge":
        	driver = new EdgeDriver();
	       break;
		   default: System.out.println("Invalid Driver");
			break;
		}	

		driver.get(" : https://thinksys.myworkmyday.com/login");
		String title = driver.getTitle();
		System.out.println(title);
		driver.findElement(" : search");
		driver.sendKeys(": search", " : macbook");
		driver.click(": search icon");
		driver.quit();
		
		System.out.println("----------------");
				
	}

}
