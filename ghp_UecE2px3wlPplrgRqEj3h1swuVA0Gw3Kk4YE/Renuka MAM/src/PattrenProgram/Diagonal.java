package PattrenProgram;

public class Diagonal
{
	public static void main(String[] args)
	{
		int n=5;
		System.out.println("primary diagonal");
		
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==j)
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
		System.out.println("Secondary diagonal");
		int n1=5;
		for(int i=1;i<=n1;i++)
		{
			for(int j=1;j<=n1;j++)
			{
				if(i+j==n+1)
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
