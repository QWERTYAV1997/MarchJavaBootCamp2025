package WebDeriverArch;

public class EdgeDriver implements WebDriver{
	
	public EdgeDriver(){
		System.out.println("Launch EdgeDriver browser");
		
	}

	@Override
	public void get(String url) {
		System.out.println("Launch URL"  + url);
		
	}

	@Override
	public String getTitle() {
		System.out.println("Launch URL");
		return "My title";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("Find an element"+ ele);
		
	}

	@Override
	public void click(String ele) {
		System.out.println("Click on element" + ele);
		
	}

	@Override
	public void sendKeys(String ele, String value) {
		System.out.println("enter the value in ele"  + ele + " value " + value);
		
	}

	@Override
	public void quit() {
		System.out.println("QUIT the browser");
		
	}

}

