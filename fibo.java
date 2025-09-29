package Test;

public class fibo {
	public static void main(String[]args)
	{
		int num = 5;
		int t=0;
		int t1 = 1;
		int temp = 0;
		
		for(int i=0;i<=num;i++)
		{
			temp = t+t1;
			System.out.println(t);
			t = t1;
			t1 = temp;
		}
	}

}
