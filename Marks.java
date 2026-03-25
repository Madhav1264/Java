import java.util.Scanner;
public class Marks {
	public static void main(String[] arg) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the marks:");
		int marks = sc.nextInt();
		if(marks>=450) {
			System.out.print("Grade is S");
		}
		else if(marks>=400)
		{
			System.out.print("Grade is A");
		}
		else if(marks>=350)
		{
			System.out.print("Grade is B");
		}
		else if(marks>=300)
		{
			System.out.print("Grade is c");
		}
		else 
		{
			System.out.print("Grade is F");
		}
	}

}
