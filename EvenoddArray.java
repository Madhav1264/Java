import java.util.Scanner;
public class EvenoddArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of elements : ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		int evenCount = 0;
		int oddCount = 0;
		System.out.println("Enter array elments :");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
			if (arr[i]%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		System.out.println("Even number count = " + evenCount);
		System.out.println("odd number count = " + oddCount);
		
	}

}
