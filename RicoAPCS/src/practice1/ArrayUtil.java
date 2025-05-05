package practice1;

public class ArrayUtil {
	
	public static void printArray(int arr[]) {
		for(int value : arr)
			System.out.print(value + " ");
	}
	
	public static void shiftArray(int arr[], int num) {
		for (int i = arr.length - 1; i > 0; i--) {
			arr[i] = arr[i-1];
		}
		arr[0] = num;
	}
}
