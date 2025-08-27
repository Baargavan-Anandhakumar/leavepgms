package practice;

public class cvandcs {
	public static void main(String[] args) {
		String str="Javaa Programing";
		char []ch=str.toLowerCase().toCharArray();
		int vc=0;
		int cc=-1;
		for(char c:ch)
		{
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				vc++;
			}
			else
				cc++;
		}
		System.out.println(str);
		System.out.println(vc);
		System.out.println(cc);
	}
}
