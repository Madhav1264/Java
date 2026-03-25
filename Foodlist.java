import java.util.Scanner;
public class Foodlist {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Menu");
		System.out.println("1.Biriyani");
		System.out.println("2.Fried Rice");
		System.out.println("3.chicken 65");
		System.out.println("4.Water bottle");
		System.out.println("5.Meals");
		System.out.println("Order the Items");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println(" you are Selected Biriyani");
			break;
		case 2:
			System.out.println(" you are Selected Fried rice");
			break;
		case 3:
			System.out.println(" you are Selected Chicken 65");
			break;
		case 4:
			System.out.println(" you are Selected Water bottle");
			break;
		case 5:
			System.out.println(" you are Selected Meals");
			break;
			default:
				System.out.println("Invalid item");
	}

}
}
