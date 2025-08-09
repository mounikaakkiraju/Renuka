package PattrenProgram;

public class Assign11
{
	public static void main(String[] args) 
	{
		int n=4;
		int num=1;
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=n*2-1;j++)
			{
				if(i+j>=n+1 && j-i<=n-1)
				{
					System.out.print(num+" ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			num++;
			System.out.println();
		}
		
	}

}
