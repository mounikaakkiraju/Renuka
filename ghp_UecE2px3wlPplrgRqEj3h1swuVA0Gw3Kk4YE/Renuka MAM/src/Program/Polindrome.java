package Program;

public class Polindrome 
{
	public static void main(String[] args) 
	{
		int n=120;
		int rev=0;
		for(int i=n;i>0;i=i/10)
		{
			int rem=i%10;
			 rev=rev*10+rem;
		}
		if(n==rev)
		{
			System.out.println("its an Palindrome");
		}
		else
		{
			System.out.println("its not a palindrome");
		}
		
	}

}
