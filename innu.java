import java.util.Scanner;
class DivisableNyumber

{
	public static void main(String[] arg)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int n =sc.nextInt();
		System.out.println("Enter the Divisable Number:");
		int d =sc.nextInt();
		if(n%d==0)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("No");
		}
	}
}