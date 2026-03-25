public class FinallyDemo {
	public static void divideNumber(int a,int b) {
		try {
			int result = a / b;
			System.out.println("Result :" + result);
		}
		catch(ArithmeticException e) {
			System.out.println("Error: csnnot divide by zero");
		}
		finally {
			System.out.println("Finally block always executes");
		}
		
		
	}
	public static void main(String[] args) {
		divideNumber(10, 2);
		divideNumber(10, 0);
		divideNumber(10, 5);
		
	}

}