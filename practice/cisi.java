package practice;

import java.util.*;

public class cisi {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Principle amount");
		float p = sc.nextInt();
		System.out.println("ROi");
		float r = sc.nextInt();
		System.out.println("time peroid");
		float t = sc.nextInt();

		System.out.println("Simple interest");
		float si = (p * r * t) / 100;
		System.out.println(si);

		System.out.println("Compund interest");
		float ci = (float) (p * (Math.pow((1 + r / 100), t)) - p);
		System.out.println(ci);
	}

}
