import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		   System.out.print("Enter the First number : ");
		   int num1 = sc.nextInt();
		   System.out.print("Enter the Second number : ");
		   int num2 = sc.nextInt();
		   System.out.print("Choose operation : + - * / % ");
		      char op = sc.next().charAt(0);
		           switch(op) {
		           case '+':
		        	   System.out.println("Result = " + (num1+num2));
		           break;
		           case '-':
			           System.out.println("Result = " +(num1-num2));
			           break;
		           case '*':
			           System.out.println("Result = " +(num1*num2));
			        
			           break;
		           case '/':
			           System.out.println("Result = " +(num1/num2));
			           break;
		           case '%':
			           System.out.println("Result = " +(num1%num2));
			           break;
			           default:
			           
				           System.out.println("Inavalid Operatoe:");
				           
		           }
	}

}
