package StringConcepts;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		String str = "hi this is my java code and i am so happy";
		
		System.out.println(str.length());//41
		//System.out.println(str.charAt(41));//41 - SIOB ERROR (String Index OB)		
		//System.out.println(-1);//SIOB
		
		System.out.println(str.indexOf('h'));//0
		System.out.println(str.indexOf('i'));//1 - 1st occurrence of i
		
		System.out.println("---------------------------------");
		System.out.println(str.indexOf('i',str.indexOf('i')+1));
		
		System.out.println(str.indexOf('i',str.indexOf('i', str.indexOf('i')+1)+1));
		//3rd occurrence of i
		
		System.out.println("---------------------------------");
		System.out.println(str.indexOf("java"));
		System.out.println(str.indexOf("python")); //-1
		
		System.out.println("---------------------------------");
		String msg = "welcome admin";
		if (msg.indexOf("admin")==8) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
		System.out.println("---------------------------------");
		//contains : 
		
		String mg = "I love java programming ";
		if(mg.contains("java")) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
			
		System.out.println("---------------------------------");
		String url = "https://thinksys.myworkmyday.com/login";
		if(url.indexOf("https")==0) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
		
		System.out.println("---------------------------------");
		//trim :
		
		String t= "        hello string  ";
		System.out.println(t.trim());
		
		System.out.println("---------------------------------");
		//replace :
		
		String r = " hello selenium  ";
		System.out.println(r.replace(" ", ""));
		
		String dob = "01-01-1990";
		System.out.println(dob.replace("-", "/"));
		
		String mg1 = "I love java programming ";
		System.out.println(mg1.replace("java", "python"));
		
		//lowercase and Uppercase 
		String pop = "I love java programming ";
		System.out.println(pop.toUpperCase());
		System.out.println(pop.toLowerCase());
		
		System.out.println("---------------------------------");
		//StartsWith:
        
		System.out.println(pop.startsWith("I love"));
		System.out.println(pop.endsWith("programming"));
		
		System.out.println("---------------------------------");
		//equals :
		
		String m1 = "hello selenium";
		String m2 =  "hello selenium  ";
		
		System.out.println(m1.equals(m2));
		System.out.println(m1.equalsIgnoreCase(m2));
		
		System.out.println("---------------------------------");
		//splits :
		
		String lang = "Java_python_javascript_Ruby";
		String s[] = lang.split("_");
		System.out.println(s[0]);
		System.out.println(Arrays.toString(s));
		
		System.out.println("---------------------------------");
		
//		String top= "NaveenxXhelloXxXtestingXXxXautomat";
//		
//		String t1[] = top.split("xX");
//		
//		System.out.println(t1[0]);
//		System.out.println(t1[1]);
//		System.out.println(t1[2]);
//		System.out.println(t1[3]);
//		System.out.println(t1[4]);
		
		System.out.println("---------------------------------");
		
		String data = "pooja:sharma:banglore:SDET:IBM:QA";
		String d[] = data.split(":");
		
		for (String e: d) {
			System.out.println(e);
		}
		
		System.out.println("---------------------------------");
		//
		String domian = "pooja.sharma.banglore.SDET.IBM.QA";
		String dom[] = domian.split("\\.");//consider it normal dot
		System.out.println(dom[0]);
		
		//
		String tree = "sonali||sharma||banglore||SDET||IBM||QA";
		String tr[] = tree.split("\\|\\|");//consider it normal dot
		//with split method two backslash
		System.out.println(tr[0]);
		
		//escape character : .| ||
		System.out.println("---------------------------------");
		
		String xpath = "//input(@id=\"automation\"]";
		System.out.println(xpath);
		
	    String message = "I love \"java\"programming ";
	    //within string one back slash
		System.out.println(message);
		
	    String msge = "I love 'java' programming ";
		System.out.println(msge);
		
        //subString
		String trmsg = "your order ID is 12345";
		System.out.println(trmsg.substring(3));
		System.out.println(trmsg.substring(0,6));
		//gives upto 6 only [0,6)
		System.out.println(trmsg.substring(trmsg.indexOf("is")+3,trmsg.length()));
		
		
	}

}
