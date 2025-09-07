package MyPackage;

public class BMW extends Car {
	
	@Override
	public void start() {
		System.out.println("BMW -- start");
	}
	
	@Override
	protected void stop() {
		System.out.println("BMW -- stop");
		}
	
	//Private can not be overridden
	//Individual method of BMW child class
	private void refuel() {
		System.out.println("BMW -- refuel");
		}
	
	@Override
	protected void autoparking() {
		System.out.println("BMW -- auto parking");
	}
	
	
	
	
	
}