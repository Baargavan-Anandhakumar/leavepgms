package practice;

import java.util.Scanner;

public class noofprimeno {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i = 2; i <= n; i++) {
			boolean isp=true;
			for(int j=2;j<i;j++)
			{
				if(i%j==0) {
					isp=false;
					break;}
			}
			if(isp)
			System.out.println(i);
		}

	}

}
