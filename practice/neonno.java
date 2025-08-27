// 9*9=81.......8+1=9
package practice;

import java.util.Scanner;

public class neonno {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numm");
		int num=sc.nextInt();
		int ansc=num*num;
		int sum=0;
		while(ansc>0)
		{
			int dig=ansc%10;
			sum=sum+dig;
			ansc=ansc/10;
		}
		if(sum==num)
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("no");
		}
	}

}
