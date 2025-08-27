package practice;

import java.util.Scanner;

public class multable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int what=sc.nextInt();//no
		int many=sc.nextInt();//how many
		for(int i=1;i<=many;i++)
			System.out.println(i+" * "+what+" = "+i*what);
	}

}
