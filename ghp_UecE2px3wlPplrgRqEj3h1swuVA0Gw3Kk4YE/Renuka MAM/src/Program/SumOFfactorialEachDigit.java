package Program;

public class SumOFfactorialEachDigit 
{
	public static void main(String[] args) 
	{
		int n=254;
		int sum=0;
		int rem=0;
		for(int i=n;i>0;i=i/10)
		{
			rem=i%10;
			
			int fact=1;
			
			for(int x=1;x<=rem;x++)
			{
				fact=fact*x;
				
			}
			sum=sum+fact;		
		}
		System.out.println(sum);
		
	}

}
