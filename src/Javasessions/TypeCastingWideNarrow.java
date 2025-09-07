package Javasessions;

public class TypeCastingWideNarrow {

	public static void main(String[] args) 
	{
		byte b1  = 10;
		byte b2  = 20;  //as per compiler if not type-cast than will give an error
		
        int  b4 = b1+b2;
        System.out.println(b4); 
        long b5 = b1+b2;
        System.out.println(b5);        
        
        // Gives you an error short b4=b1+b2 ; 
        
        short s1 = 1000 ;  //Range -32768 to +32767
        short s2 = 2000 ;
        int   s4 = s1+s2;  //any byte and short data type stored inside integer variable
        
        System.out.println(s4);
        
        byte t = 10;
        short s = t;
        System.out.println(s);   //widening (byte can fit into other data-types) and //narrowing type-casting is shrinking and data loss
                                      
        int i = t;
        int p = 200;
        byte m = (byte) p;     ///integer p can't be converted to byte directly hence do type-casting //20 - o/p
        System.out.println(m); //-128 to 127 = total 256 no. = 200-256 = -56  //NARROWING
        
        short k = 1000;
        byte  n = (byte) k ; 
        System.out.println(n); //256*5-1000 = -24 //byte range 
        
        short h = 25;
        int j = h;
        System.out.println(j);
        
        int total = 128;
        byte bill = (byte) total ; 
        System.out.println(bill);   //256-400 = loosing data as size of byte only till 127
        
        System.out.println ("------------------------");
        
        byte price = 100;
        short p1 = price ;
        int p2 = price ;
        long p3 = price ;
        float p4 = price ;
        double p5 = price ;
        
        System.out.println(price);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        
        System.out.println ("------------------------");
        
        double bmi = 200.22;
        
        float bmf = (float) bmi ;  
        System.out.println(bmf);
        
        long bml = (long)bmi;
        System.out.println(bml);
        
        int bmI = (int)bmi;
        System.out.println(bmI);
        
        short bmu = (short)bmi;   
        System.out.println(bmu);
        
        byte bmb = (byte)bmi;   
        System.out.println(bmb);
        
        System.out.println ("------------------------");
        
        float price1 = 200.22f;
       
        long bml1 = (long)price1;
        System.out.println(bml1);
       
        int bmI2 = (int)price1;
        System.out.println(bmI2);
       
        short bmu3 = (short)price1;   
        System.out.println(bmu3);
       
        byte bmb4 = (byte)price1;   //200.22 >> 200 >> 200-256 >> -56 Narrowing and data loss 
        System.out.println(bmb4);
        
        System.out.println ("------------------------"); //best data-type for conversion depends on the output
        
        
        //byte > short > char > int > long > float > double
        
        long num = 1200;
        float nf = num ;
        System.out.println(nf);
        
        char ch = 'a';
        byte ci  = (byte) ch; //97 here ci can't be byte
        System.out.println(ci);
        
        short cs = (short) ch ; //narrowing
        System.out.println(cs);
        
        int cb = ch;
        System.out.println(cb);
        
        long cl = ch;
        System.out.println(cl);
        
        float cf = ch;
        System.out.println(cf);
        
        double cd = ch;
        System.out.println(cd);
        
        char th = 'A';
        byte tb = (byte)th;
        System.out.println(tb);
        
        long test = 98;
        char ce = (char) test;
        System.out.println(ce);
        
        float pr = 99.33f;
        char cp = (char)pr; 
        System.out.println(cp); //c
        
        byte number = 065;   //interview question - Ans 53 - by means of Octal no. base
        System.out.println(number);  //octal range always between 0 to 8
        
        //octal start with 0- and base - 8
        
      // two nos. stored and saved in int in java 
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
	}

}
