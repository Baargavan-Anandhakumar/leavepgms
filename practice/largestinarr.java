package practice;

public class largestinarr {

	public static void main(String[] args) {
		int arr[] = { 27, 83, 14, 59, 6 };
		int max = arr[0];
		for (int x : arr) {
			if (x > max) {
				max = x;
			}
		}
		System.out.println(max);

	}

}
