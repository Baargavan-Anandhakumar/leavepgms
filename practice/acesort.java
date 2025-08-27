//acsending order sort	
package practice;

import java.util.Arrays;

public class acesort {

	public static void main(String[] args) {
		int arr[] = { 27, 83, 14, 59, 6 };
		for (int i = 0; i < arr.length - 1; i++) {//use the n-1 if got the runtime array leng
			for (int j = 0; j < arr.length - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
