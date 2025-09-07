package ExceptionHandling;

public class Employee {
	
	String name ;

	public static void main(String[] args) {
		
		System.out.println("A");
		System.out.println("A");
		System.out.println("A");
		
		
		try {
		int i = 9/0; //Arithmetic exception : AE Run time/Unchecked Exception Program terminated
		//Not printed : System.out.println("Hello world");
		
		int num[] = new int[2];
		num[4] = 100;//AIOB
		
		Employee obj = new Employee();
		obj = null;
		obj.name = "tom";  //NPE
		System.out.println("hello world");
		
		
		}
		
       catch(Error e) {
    	   System.out.println("error is coming....");
    	   e.printStackTrace();
       }
		
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Out Of Bounds Exception COMING HERE");
        	e.printStackTrace();
		}
		
        catch (NullPointerException e){
        	System.out.println("Null Pointer Exception COMING HERE");
        	e.printStackTrace();
		}
		
		catch (ArithmeticException e){
			//Reporting
			System.out.println("Arithmetic Exception COMING HERE");
		    e.printStackTrace(); //full info of that exception
		}	
		
		    catch(RuntimeException e) {//GENERAL EXCEPTION SHOULD BE PLACED AT LASTS 
			System.out.println("some exception is coming......");
			e.printStackTrace();
		    }
	
		catch(Exception e) {//GENERAL EXCEPTION SHOULD BE PLACED AT LASTS 
		System.out.println("some exception is coming......");
		e.printStackTrace();
	    }
		
		    catch(Throwable e) {//GENERAL EXCEPTION SHOULD BE PLACED AT LASTS 
			System.out.println("some exception is coming......");
			e.printStackTrace();
		    }

		System.out.println("Bye");
	
	}

}
