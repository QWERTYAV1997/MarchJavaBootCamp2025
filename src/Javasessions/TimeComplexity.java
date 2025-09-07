package Javasessions;

public class TimeComplexity {

	public static void main(String[] args) {
		
		int i = 10;
		//O(1)
		System.out.println(i);
		//O(1)
		//constant time
		
		int x = 10;
		int y = 5;
		if(x>y) {
			System.out.println("hii"); 
		}
		else {
			System.out.println("bye");
		}
		//O(1)
		//switch - case: O(1)
		
		int num = 10;
		for(int p = 1; p<=num; p++) {
			System.out.println(p);
		}
		//1+1+n+n+n=> 3n+2 : linear equation
		//3n+2 ==> 3n --> n --> O(n)
		
		//1 hr --> 0.000001 + 10  mins + 0.000001 + 50 mins
		int total = 1;   
		while(total<=10) {            //
			System.out.println(total);
				if(total == 5) {
					System.out.println("hello!!");
					break;
				}
			total++;
        }//Time complexity = 1+n+n+1 (time only prints hello)+n+n = 4n+2 = O(N)
		 //(+2 is negligible)
		
		for (int m=1;m<=100;m++) {
			System.out.println("Calculating logic");
			if(m==200) {
				System.out.println("bye");
				break;
			}m++;
			
			System.out.println("value is updated");
		}  //Time complex. : 1+n+n+n+n+n+n = 6n+1
		
//		for (int m=1;m>=100;m++) {
//			System.out.println("Calculating logic");
//			if(m==200) {
//				System.out.println("bye");
//				break;
//			}m++;
//			
//			System.out.println("value is updated");
//		}  //Time complex. : 1 = O(1);
		
		
//		for (int U=1;U<=100;U++) {
//				System.out.println("value is updated");
//			}
//			
//			for (int V=1;V<=5;V++) {
//				System.out.println("value is updated");
//			}
//	    //Time Complexity = (1+n+n+n+1+n+n+n) = 6n  //Parallel loops 
//			
//		}
		
		System.out.println("--------------------");
		
		for (int row=1;row<=10;row++) {

		for (int col=1;col<=10;col++) {
			System.out.print(row+"  "+col);
		}
		System.out.println();
       //Time Complexity = (1+n+n+n)(1+n+n+n) = 9n^2  
	   //Nested loops = O(n^2) = Quadratic  
		
		System.out.println("--------------------");
		
		int w = 1;
		int z = 1;
		while(w<=10) {
			while(w<=10) {
			System.out.print(w+""+z+"");
			z++;
		}
		System.out.println();
		w++;
		
		//1+1+(n+n+n)(n+n+n) = O(n^2)
		for (int r=1;r<=10;r++) {
			for (int l=1;l<=10;l++) {
				for (int q=1;q<=10;q++) {
					System.out.print(r+" "+l+q+" ");
		}}}	
		
   //O(n^3) = Rare use case //O(n^k)   
   //O(n) is less better than o(log n)		
   //O(log n) = Binary Search is best algorithm since its faster 
   //performance sequence : O(1)>O(log n)>O(n)>O(n^2)>....>O(n^k)
   //Linear search algorithm : 		
		// k = n/2;
		// log k = log(n/2)
		// log k = log n - log 2 (base 2 all)
		// log k = log n - 1 
		//log n (base k) : binary search k=2;
		
		
		}
	}
		

				
}

}
