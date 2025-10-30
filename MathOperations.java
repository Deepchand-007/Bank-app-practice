package practice;



public class MathOperations {
	

	public static void main(String[] args) throws Exception  {
		int a=20;
		int b=0;
		try {
			int result=a/b;
			System.out.print(result);
		}
		catch(Exception  e){
throw new Exception("dont devide by zero");
		}
		System.out.print("result");
}
}
