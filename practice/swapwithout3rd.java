package practice;

import java.util.Scanner;

public class swapwithout3rd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int x=3;
		int y=7;
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println(x);
		System.out.println(y);
	}

}
