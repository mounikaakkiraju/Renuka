package PattrenProgram;

public class Assign10
{
	public static void main(String[] args) 
	{
		int n=4;
		int num=1;
		for(int i=1;i<=n;i++)
		{
			
			for(int j=1;j<=n;j++)
			{
				if(j>=i)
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
