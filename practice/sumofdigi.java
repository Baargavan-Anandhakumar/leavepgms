package practice;

import java.util.Scanner;

public class sumofdigi {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numm");
		int num=sc.nextInt();
		int sum=0;
		while(num>0)
		{
			int digi=num%10;
			sum=sum+digi;
			num=num/10;
		}
		System.out.println(sum);
	}

}
