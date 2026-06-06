package array2;

import java.util.Scanner;

public class RotateKtimes {
	    public static void main(String[] args) {
	        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80};
	        int k = 2; // Anticlockwise rotations
	        int m = 3; // Elements fixed on the right side

	        int n = arr.length;
	        int rotateSize = n - m;

	        int[] temp = new int[rotateSize];

	        // Left rotate first (n-m) elements by k positions
	        for (int i = 0; i < rotateSize; i++) {
	            temp[i] = arr[(i + k) % rotateSize];
	        }

	        // Copy back to original array
	        for (int i = 0; i < rotateSize; i++) {
	            arr[i] = temp[i];
	        }

	        // Print final array
	        System.out.print("Output: ");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}

