package practice;

public class linearsearch {
	public static void main(String[] args)
	{
		int arr[] = { 27, 83, 14, 59, 6 };
		int t=15;
		for(int x:arr)
		{
			if(x==t)
			{
				System.out.println("Element found");
				return;
			}
		}
		System.out.println("Element no foudn");
	}
}
