package OOP_Abstract;

public class LoginPage extends Page {

	
	int price =50;
	
	
	public LoginPage() {
		System.out.println("LP -- Default constructor");
	}
	
	public LoginPage(int a) {
		System.out.println("LP -- one param constructor"+a);
	}
	
	public LoginPage(int a,int b) {
		System.out.println("LP -- two param constructor"+a+b);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void title() {
		System.out.println("LP--TITLE");
		
	}

	@Override
	public void url() {
		System.out.println("LP--URL");
		
	}
	
	@Override
	public void defaulttime() {
		System.out.println("Page--loading time is 5 sec.");	
	}

	public void dologin(String un , String pwd) {
		System.out.println("Page--Enter the user name."+un);	
		System.out.println("Page--Enter the user name."+pwd);
		System.out.println("click on login button ");
		System.out.println("User is logged in ");
	}
	
}
