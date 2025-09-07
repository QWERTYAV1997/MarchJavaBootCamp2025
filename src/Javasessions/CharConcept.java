package Javasessions;

public class CharConcept {

	public static void main(String[] args) {
		
		//ASCII Values - a-z: 97-122 UNIVERSAL VALUES
		//A-Z :65-90
		//0-9 :48-57 
		//Simple-----Type-----casting----------Concepts
		
        char ch = 'a';
        char bh = 'b';
        
		System.out.println(ch+bh);
		System.out.println(ch);
		System.out.println(ch-bh);
		System.out.println(ch/2);
		System.out.println('a'+'A');
		System.out.println("HELLO"+"WORLD"+(ch+bh));
		
		char th = '*';
		System.out.println(th+0);
		
		char yh = 'a';
		System.out.println((byte)yh); //ASCII MAX Value is 127 so byte is suitable
		
		char rh = 'a';
		char ph = 'b';
		int er = 100;
		
		System.out.println((char)97);
		System.out.println((char)16001);
		System.out.println((char)32);
		System.out.println((char)97 +""+ (char)98);	//ab
		System.out.println((char)0);
		
		int k= 'a';
		System.out.println((char)k);
	}
}
