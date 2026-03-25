public class functionpowertwo {
	static boolean isPowerofTwo(int n) {
		if(n<=0) {
			return false;
		}
		while (n%2==0) {
			n=n/2;
		}
		return n== 1;
	}
	public static void main(String[] args) {
		int num = 16;
		if (isPowerofTwo(num)) {
			System.out.println(num + " is a power of 2");
		}
		else {
			System.out.println(num + "is NOT a Power of 2");
		}
	}

}
