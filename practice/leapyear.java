package practice;

import java.util.Scanner;

public class leapyear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int x=sc.nextInt();
		if(x%4==0&&x%100!=0)
		System.out.println("Leap year");
		else
			System.out.println("not");
	}

}
