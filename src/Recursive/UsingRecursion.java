package Recursive;

public class UsingRecursion {

	public static void main(String[] args) {
		int result = Numbers(12345);
		System.out.println(result);
	}
	
	public static int Numbers(int input)
	{
		if(input == 0)
		{
			return 0;
		}
		else {
			int ld = input % 10;
			int rd = input / 10;
			int res = ld + Numbers(rd);
			return res;
		}
	}
}
