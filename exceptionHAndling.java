package practice;
import java.util.*;


public class exceptionHAndling {
	
	
	public static void main(String args[]) {
		Scanner sc =new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		try {
			if(a<b) {System.out.println("numerator is should greater than denominator");
				
			}if(a==0||b==0) {System.out.println("neither one should not be zero");
			}
			
		int result=a/b;
		System.out.println(result);
		}
		catch(ArithmeticException e){
			System.out.println(e.getMessage());
			
		}
		
		sc.close();	}
	
}
