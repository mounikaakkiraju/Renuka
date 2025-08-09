package Program;

public class LargestDigit
{
	public static void main(String[] args)
	{
		int n=123842;
		int max=0;
		for(int i=n;i>0;i=i/10)
		{
			int rem=i%10;	
			if(max<rem)
			{
				max=rem;
			}
			
		}
		System.out.println(max);
		
	}

}
