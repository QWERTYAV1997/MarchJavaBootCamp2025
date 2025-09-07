package TestingKeyword;

public class Car {
	
	int speed = 100;
	
	public  Car() {
		this(500 ,1000);
		System.out.println("Car--default const......");

	}
	
	public  Car(int i) {
		System.out.println("Car--param const.." + i);

	}
	
	public  Car(int i,int j	) {
		System.out.println("Car--param const.." + (i+j));

	}

	public  void start() {
		System.out.println("Car--start");

	}
	
	public  void stop() {
		System.out.println("Car--stop");

	}

}
