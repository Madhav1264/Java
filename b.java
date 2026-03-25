import java.util.Scanner;
public class b {
public static void main(String[] args)
{
	Scanner scan = new Scanner(System.in);
	int max1,max2;
	int a = scan.nextInt();
	int b = scan.nextInt();
	int c = scan.nextInt();
	int d = scan.nextInt();
	
	if(a>b)
	{
		max1=a;
	}
	else
	{
		max1=b;
	}
	if(c>b)
	{
		max2=a;
	}
	else
	{
		max2=b;
	}
	if(max1>max2)
	{
		System.out.print(max1);
	}
	else
	{
		System.out.print(max2);
	}
	
	
}
}
