package practice;

import java.util.Scanner;

public class armstr {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int rec = sc.nextInt();
		int x = rec;
		int c = 0;
		while (rec > 0) {
			int digi = rec % 10;
			rec = rec / 10;
			c++;
		}
		rec = x;
		int tot = 0;
		while (rec > 0) {
			int digi = rec % 10;
			tot = (int) (tot + Math.pow(digi, c));
			rec = rec / 10;
		}
		if (tot == x) {
			System.out.println("armstorng no");
		} else
			System.out.println("not an");
	}

}
