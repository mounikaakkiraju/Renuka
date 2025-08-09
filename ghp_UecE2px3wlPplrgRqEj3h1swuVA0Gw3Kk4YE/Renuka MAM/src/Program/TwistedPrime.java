package Program;

public class TwistedPrime 
{
	public static void main(String[] args) 
	{
		int n=17;
		int rev=0;
		int count1=0;
		int rem=0;
		int count2=0;
		
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count1++;
			}
		}
		if(count1==2)
		{
			for(int x=n;x>0;x=x/10)
			{
				rem=x%10;
				rev=rev*10+rem;
			}
			System.out.println(rev);
		
		for(int y=1;y<=rev;y++)
		{
			
			if(rev%y==0)
			{
				count2++;
			}
		}
		if(count2==0)
		{
			System.out.println("its a twisted Prime number");
		}
		else
		{
			System.out.println("its not a twisted prime number");
		}
		}
	}

}
