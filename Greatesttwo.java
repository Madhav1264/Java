import java.util.Scanner;
public class Greatesttwo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first Number :");
		int a = sc.nextInt();
		System.out.print("enter second number:");
		int b = sc.nextInt();
		int max = (a>b)?a:b;
		System.out.println("Greatest number is :"+max);
		
	}

}
     