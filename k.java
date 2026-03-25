import java.util.Scanner;
public class k {
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		if(n>=0)
		{
			System.out.print(n);
		}
		else
		{
			System.out.print(n*-1);
		}
	}

}
