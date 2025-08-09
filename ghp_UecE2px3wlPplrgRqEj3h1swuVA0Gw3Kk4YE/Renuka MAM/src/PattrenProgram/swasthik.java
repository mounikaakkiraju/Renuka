package PattrenProgram;

public class swasthik 
{
	public static void main(String[] args)
	{
		int n=6;
		for(int i=1;i<=n*2-1;i++)
		{
			for(int j=1;j<=n*2-1;j++)
			{
				if((j==n || i==n) || (i==1 && j>=n)  || (j==n*2-1&&i<=n) || (i==n*2-1&&j>=n))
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
