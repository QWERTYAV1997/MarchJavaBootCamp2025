package ExceptionHandling;

public class Utility {

	public static void main(String[] args) {
		// throw : create your own exception
		// throw exception deliberately

		String data = null;

		if (data == null) {

			System.out.println("Data is not available");
			throw new RuntimeException("===data is null===");
		}
		System.out.println("Bye!!!!"); // dead code

	}

}
