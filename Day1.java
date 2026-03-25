import java.util.Scanner;
class Day1
{
	public static void main(String[] arg)
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the number");
		int n =scan.nextInt();

		if(n%5==0)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("No");
		}
	}
}
