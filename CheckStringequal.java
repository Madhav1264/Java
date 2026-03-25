import java.util.Scanner;
public class CheckStringequal {
	public static boolean checkEqualIgnoreCase(String str1 ,String str2) {
		return str1.equalsIgnoreCase(str2);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first string : ");
		String s1 = sc.nextLine();
		System.out.print("Enter Second string : ");
		String s2 = sc.nextLine();
		boolean result = checkEqualIgnoreCase(s1,s2);
		if(result) {
			System.out.println("String are equal (ignoring cases)");
		}
		else {
			System.out.println("String are not equal ");
		}
		
	}

}
