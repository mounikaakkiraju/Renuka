package Program;

public class CkeckStartingDigitEvenOROdd 
{
	public static void main(String[] args)
	{
		int n=3456;
		int rem=0;
	for(int i=n;i>0;i=i/10)
	{
	       rem=i%10;
	}
	System.out.println(rem);
	
	if(rem%2==0)
	{
		System.out.println("starts with even num");
	}
	else
	{
		System.out.println("starts with Odd number");
	}
		
		
		
		
	}

}
