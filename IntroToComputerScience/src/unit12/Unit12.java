package unit12;

import java.util.Arrays;


public class Unit12 {
	public static void main(String[] args) {
	// ARRAYS
		
		// DRAW
		int array[]; // Declare an int array
		array = new int[10]; // Make an array with 10 int cells
		
		array[0] = 10;
		array[1] = 20;
		array[2] = 30;
		array[3] = 40;
		array[4] = 50;
		array[5] = 60;
		array[6] = 70;
		array[7] = 80;
		array[8] = 90;
		array[9] = 100;
		// [10, 23, 30, 40, 50, 60, 70, 80, 90, 100]
		
		// CHANGE 1
		array[4] += array[7];
		System.out.println("CHANGE 1:"  + Arrays.toString(array));
		
		// CHANGE 2
		array[3] = array[4] + array[0];
		System.out.println("CHANGE 2:"  + Arrays.toString(array));
		
		// CHANGE 3
		array[2] *= 4;
		System.out.println("CHANGE 3:"  + Arrays.toString(array));
		
		System.out.println("FINAL: " + Arrays.toString(array) + "\n");
		
		
		// ANOTHER WAY
		int array2[] = new int[] { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		System.out.println("DIFFERENT WAY: " + Arrays.toString(array2));
		
		// ANOTHER WAY 2
		int array3[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		System.out.println("DIFFERENT WAY 2: " + Arrays.toString(array3));
		
		/*
		 * Make an array of double values that contain
		 * 1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7, 8.8, 9.9
		*/
		double array4[] = new double[] { 1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7, 8.8, 9.9 };
		System.out.println("\nDOUBLE ARRAY: " + Arrays.toString(array4));
		
		
		
		
	}
}
