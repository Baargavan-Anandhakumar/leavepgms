package practice;

import java.util.Arrays;

public class binarysearch {

	public static void main(String[] args) {
		int arr[] = { 27, 83, 14, 59, 6 };
		int t = 15;
		int end = arr.length-1;
		int start = 0;
		Arrays.sort(arr);
		while (start <= end) {
			int mid = (start + end) / 2;
			if (t == arr[mid]) {
				System.out.println("Element found return");
				return;
			} else if (t > arr[mid]) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		System.out.println("Element no tfound");
	}

}
