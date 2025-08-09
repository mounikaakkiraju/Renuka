package Program;

public class XylemORphloem
{
	public static void main(String[] args)
	{
		int n=1234;
		int last=n%10;
	    n=n/10;
		
		int isum=0;
		int Osum=0;
		int i=n;
		for(;i>=10;i=i/10)
		{
			
			int rem=i%10;
			isum=isum+rem;
		}
		System.out.println(isum);
		Osum=i+last;
		System.out.println(Osum);
		if(isum==Osum)
		{
			System.out.println("its a xylem number");
		}
		else
		{
			System.out.println("its a phloem number");
		}
		
	}

}
