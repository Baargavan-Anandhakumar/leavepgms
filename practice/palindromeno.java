package practice;

import java.util.Scanner;

public class palindromeno {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rec=sc.nextInt();
		int ans=0;
		int rev=rec;
		while(rec>0)
		{
			int digi=rec%10;
			ans=digi+ans*10;
			rec=rec/10;
		}
		if(rev==ans)
		{
			System.out.println("panlindrom no");
		}
		else
		{
			System.out.println("nO");
		}
	}

}
