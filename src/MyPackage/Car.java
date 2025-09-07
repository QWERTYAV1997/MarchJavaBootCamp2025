package MyPackage;

public class Car {
	
    //Constructors 
	public Car() {
		
	}
	private Car(int a) {
		
	}
	protected Car(int a ,int b) {
		
	}
	
	Car (String a){//Default 
		
	}
	//Constructors
	
	public void start() {
		System.out.println("Car -- start");
	}
	
	protected void stop() {
		System.out.println("CAR -- stop");
		}
	
	private void refuel() {
		System.out.println("CAR -- refuel");
		}

	protected void autoparking() {
		System.out.println("CAR -- autoparking");
		
	}
	
	
		
	
}
