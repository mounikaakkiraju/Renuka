package Program;

public class AmstrongNum 
{
	public static void main(String[] args) 
	{
		int n=145;
		int count=0;
		
		
		
		for(int i=n;i>0;i=i/10)
		{
			count++;
		}	
		int sum=0;
		for(int i=n;i>0;i=i/10)
		{
			int rem=0;
			rem=i%10;
			int power=1;
			power=power*rem;
			System.out.println(power);
		}
		
		
	}

}
