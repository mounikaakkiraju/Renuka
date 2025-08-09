package PattrenProgram;

public class LeftUPTriangle
{
	public static void main(String[] args)
	{
		int n=4;
		System.out.println("Left upper Triangle");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if( i>=j )
				{
					System.out.print("* ");
				}
			}
			System.out.println();
		}
		System.out.println("----------------------");
		System.out.println("right upper triangle");
		int n1=4;
		
		for(int i=1;i<=n1;i++)
		{
			for(int j=1;j<=n1;j++)
			{
				if(i+j>=n+1)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		System.out.println("----------------------");
		System.out.println("left down");
		int n2=4;
		
		for(int i=1;i<=n2;i++)
		{
			for(int j=1;j<=n2;j++)
			{
				if(i+j<=n+1)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("----------------------");
		System.out.println("right down");
		int n3=4;
		
		for(int i=1;i<=n3;i++)
		{
			for(int j=1;j<=n3;j++)
			{
				if(j>=i)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		System.out.println("-------------------------------");
		
         int n4=7;
		
		for(int i=1;i<=n4;i++)
		{
			for(int j=1;j<=n4;j++)
			{
				if(j>=i || i+j<=n+1 || i+j>=n+1 || i>=j )
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		
		
	}

}
