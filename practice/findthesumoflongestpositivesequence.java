package practice;

public class findthesumoflongestpositivesequence {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 5, -1, -2, -3, 6, 5, -3, 1, 2, 6, 7, 8 };
		int stp = 0;
		int enp = 0;
		int statpointer = 0;
		int endpointer = 0;
		int length = 0;
		for (int i = 0; i < arr.length; i++) {
			stp = i;
			while (i < arr.length && arr[i] > 0) {
				i++;
			}
			enp = i - 1;
			int len = enp - stp;
			if (len > length) {
				statpointer = stp;
				endpointer = enp;
				length = len;
			}
		}
		int s = 0;
		for (int i = statpointer; i <= endpointer; i++) {
			s = s + arr[i];
		}
		System.out.println(s);
	}

}
