package practice;

import java.util.Scanner;

public class reveano {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rec=sc.nextInt();
		int ans=0;
		while(rec>0)
		{
			int digi=rec%10;
			ans=digi+ans*10;
			rec=rec/10;
		}
		System.out.println(ans);
	}

}
