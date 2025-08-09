package Program;

public class CountNumOfdigits
{
	public static void main(String[] args) 
	{
		int n=12335;
		int rem=0;
		int count=0;
		for(int i=n;i>0;i=i/10)
		{
			rem=i%10;
			count++;
		}
		System.out.println(count);
	}

}
