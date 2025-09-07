package StaticMethod;

import java.util.Arrays;

public class B {

	public static void main(String[] b) {
		System.out.println("B---------main");
		System.out.println(Arrays.toString(b));
	}
	
	public static void main(String[] c , String[] d) {
		System.out.println("B---------main");
		System.out.println(Arrays.toString(c));
		System.out.println(Arrays.toString(d));
	}

}
