package PattrenProgram;

public class Upper_pyramid
{
	public static void main(String[] args)
	{
		 int n=4;
			
			for(int i=1;i<=n;i++)
			{
				for(int j=1;j<=n*2-1;j++)
				{
					if(i+j>=n+1 && j-i<=n-1 )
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
			
			System.out.println("--------------------------");
			
			for(int i=1;i<=n;i++)
			{
				for(int j=1;j<=n*2-1;j++)
				{
					if(i<=j && i+j<=n*2 )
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
			
			System.out.println("------------------------------");
			
			
			for(int i=1;i<=n*2-1;i++)
			{
				for(int j=1;j<=n;j++)
				{
					if(i>=j && i+j<=n*2)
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
		System.out.println("---------------------");
		
		for(int i=1;i<=n*2-1;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i+j>=n+1 && i-j<=n-1)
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
		
		System.out.println("--------------------------------------------------");
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n*2-1;j++)
			{
				if(i+j>=n+1 && j-i<=n-1)
				{
					if((i+j)%2==0)
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}}
