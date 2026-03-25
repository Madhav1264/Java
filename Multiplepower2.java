import java.util.Scanner;
public class Multiplepower2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int num = sc.nextInt();
		System.out.print("Enter of power2	:");
		int power = sc.nextInt();
		int result=num<<power;
		int result_1=num>>power;
		System.out.println("result:" +result);
		System.out.println("result:" +result_1);
	}

}
