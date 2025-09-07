package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class browser {

	public static void main(String[] args) {

		System.out.println("open browser");
		try {
			Thread.sleep(5000);
			// 5000ms = 5s giving compile time exception
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("close browser");

		try {
			FileInputStream file = new FileInputStream("/documents/naveen.text");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		// FileNotFoundException found is Compile time / Checked Exception

	}

}
