package Program;

public class StrongNum 
{
	public static void main(String[] args)
	{
		int n=145;
		
		int rem=0;
		int sum=0;
		for(int i=n;i>0;i=i/10)
		{
			rem=i%10;
			int fact=1;
			for(int x=1;x<=rem;x++)
			{
				fact=fact*i;
				
			}
			sum=sum+fact;
		}
		System.out.println(sum);
		
	}

}
