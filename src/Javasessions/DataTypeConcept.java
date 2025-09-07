package Javasessions;

public class DataTypeConcept {

	public static void main(String[] args) 
	{
		//data types :
		//strict type rules : 
		//primitive data types - memo size is fixed 
		//non-primitive data types - memo size not fixed - Objects , strings class , collections , arrays 
		//Numeric type : Integral values - Byte , short , Integer , Long 
		//float type : Float , double  
		//Character Type - char 
		//Boolean Type - True / false
		
		//1. 1 byte = 8 bits
		//range -128  to 127 only : -2^7 to 2^7-1
		byte b = 10;
	    b = 20;
	    System.out.println(b);
	    byte b1 = 50;
	    System.out.println(b1);
	    byte b4 = -1;
	    System.out.println(b4);
        byte age = 50;
        System.out.println(age);
        
        //2.Short = size 2 bytes = 16 bits 
        //Range -32768 to 32767 : 2^15 to 2^15-1
        short sh = 1000;
        short totalbill = 4500;  //You don't use a variable and just declare in than give you a YELLO Warning 
        
        //3.Integer = 4 bytes = 32 bits 
        //range : -2^31 to 2^31-1
        int salary = 7676866;
        
        //4.Long = Size  = 8 bytes = 64 bites 
        //-2^63 to 2^63-1
        long t = 676767667799999L;   //Compiler gives error hence provide L at last
        System.out.println(t);       //Population , Stock market volume , Covid-cases etc. Big data system
        
        //for CC Mob no AAdhar no. PAN we use Since we can't perform calculations on such numbers 
        String mobino = "9797797977979797";
        
        //5.Float = 4 bytes = 32 bits
        //Range  = after dot . (5 to 6 digits)
        float f1 = 12.33f;
        System.out.println(f1);
        float sal = 34.55F;
        
        //6. Double = Size 8 Bytes = 64 bits
        //After dot 15 decimal digits 
        double d1 = -12.33333d;
        System.out.println(d1);
        System.out.println(12.33f);
        
        //BigInteger , BigDecimals -- Very long numbers handling 
        //7. Char : single digit value = Size = 16 bits = Due to Uni-codes values
        //Range = a to z , A TO Z , 0 to 9
        char ch = 'a';
        char ct = '2';    //No negative , decimal and only Single digit only added 
        System.out.println(ct); 
        
        //8.Boolean Family = True/false
        //boolean size = 1 bit only
        //Range = No range
        boolean flag = true;
        boolean flag1 = false;
           
        System.out.println(12); //By default will be INT - 4 bytes
        System.out.println((byte)12); //1 byte 
        System.out.println(12.33); //double 8 bytes
        System.out.println(12.33f); //float 4 bytes
        System.out.println(10/3);
        System.out.println(12.0/2);
        
        
        
        
        
	}
}
