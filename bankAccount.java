package practice;
import java.util.Scanner;

public class bankAccount {

	public static void main(String[] args)  {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		System.out.println("Enter second number");
		int b=sc.nextInt();

		try {
			if(b==0) {
				throw new insufficientFundsException("you should enter any number rather than zero");
			}
			else {
				System.out.println(a+b);
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		

			
		
	}
}

