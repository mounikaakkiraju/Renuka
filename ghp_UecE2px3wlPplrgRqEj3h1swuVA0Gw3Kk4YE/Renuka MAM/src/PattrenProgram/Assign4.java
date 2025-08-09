package PattrenProgram;

public class Assign4
{
	public static void main(String[] args)
	{
       int n=4;
		
		
		for(int i=1;i<=4;i++)
		{
			char ch='D';
			
			for(int j=1;j<=4;j++)
			{
				if(j+i>=n+1)
				{
					System.out.print(ch);
					ch--;
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
		
	}

}
