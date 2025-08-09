package Program;

public class AmstrongNumber 
{
	public static void main(String[] args)
	{
		int n=153;
		int count=0;
		int sum=0;
		
		for(int x=n;x>0;x=x/10)
		{
			count++;
		}
		
		
		for(int y=n;y>0;y=y/10)
		{
			int rem=y%10;
			int power=1;
			
			for(int i=1;i<=count;i++)
			{
				power=power*rem;
				
			}
			sum=sum+power;
		}
		if(sum==n)
		{
			System.out.println("Its an Amstrong Number");
		}
		else
		{
			System.out.println("its not a amstrong number");
		}
		
	}

}
