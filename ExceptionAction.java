import java.util.Scanner;

public class ExceptionAction extends Exception {
	
	Scanner sc = new Scanner(System.in);
	
	public int add() throws ArithmeticException{
		System.out.println("Enter first number");
		int a = sc.nextInt();
		System.out.println("Enter second number");
		int b = sc.nextInt();
		
		if ( a+b > 11) {
			throw new ArithmeticException();
		}
		return a+b;
	}
	
	public static void main (String []args) {
		try {
			ExceptionAction e = new ExceptionAction();
			e.add();
			
			System.out.println("Operation success...");
		}
		catch (ArithmeticException e){
			System.out.println("Operation failed...");
		}
		finally {
			try {
				Thread.sleep(4000);
				System.out.println("ShutDown...");
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
	
	}


	/*
	 * exception keyword 
	 * 1. try, execute possible code have exception 
	 * 2. catch, handle exception occur in try block 
	 * 3. finally, executes code after after try-catch block, whenever exception occur or not 
	 * 4. throw, throws exception object to handle an exception 
	 * 5. throws, declare in method name to tell the method block might be an exception
	 */
}
