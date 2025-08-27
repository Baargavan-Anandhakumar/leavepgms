package practice;

import java.util.Scanner;

public class fiboupton {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int c = 0;
		System.out.print(a + " " + b);
		for (int i = 0; i < n; i++) {
			c = a + b;
			a = b;
			b = c;
			System.out.print(" " + c);
		}

	}

}
