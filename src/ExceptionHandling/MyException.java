package ExceptionHandling;

public class MyException extends RuntimeException {

	public MyException(String msg) {
		//constructor
		//attach you own exception as runtime
		super(msg);
	}

}
