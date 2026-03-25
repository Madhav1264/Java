public class Arraylargestelement {
	static int findLargest(int arr[]) {
		int max = arr[0];
		for(int i=1; i< arr.length;i++) {
			if(arr[i] > max) {
				max = arr[i];
				
			}
		}
		return max;
	}
	public static void main(String[] args) {
		int arr[] = {10,45,23,67,12};
		int largest = findLargest(arr);
		System.out.println("Largest element in the array: " + largest);
	}

}
