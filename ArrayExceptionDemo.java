public class ArrayExceptionDemo {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 50};

        try {
            System.out.println(arr[5]); // risky code
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index! Please check array size.");
        }
    }
}