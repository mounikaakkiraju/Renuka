package Program;

public class PrintLastDigit
{
	public static void main(String[] args)
	{
		int n=12345;
		
		System.out.println(n%10);
		
		
		
		System.out.println("**extract all digits**");
		
		int num=5931;
		
		for(int i=num;i!=0;i=i/10)
		{
			int rem=i%10;
			
			System.out.println(rem);
		}
		
		System.out.println("using while loop");
		int m=5931;
		
		while(m>0)
		{
			int remainder=m%10;
			 m=m/10;
			 
			System.out.println(remainder);
		}
		
		System.out.println("using do while");
		
		int x=7890;
		do
		{
			int rem=x%10;
			System.out.println(rem);
			x=x/10;
		}
		while(x>0);
		
			
		
	}

}
