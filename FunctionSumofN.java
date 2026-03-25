public class FunctionSumofN {
	static int findsum(int n) {
		int sum =0;
		
		for(int i=1;i<=n;i++) {
			sum = sum + i;
		}
		return sum;
	}
	public static void main(String[] args) {
		int n = 5;
		int result = findsum(n);
		System.out.println("Sum of first " + n + "number is : " + result);
	}

}
