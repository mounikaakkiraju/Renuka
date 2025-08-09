package StringPro;

public class ReverseTheWords
{
	public static void main(String[] args) 
	{
		String n="hello hi bye welcome";
		
		String a[]=n.split(" ");
		
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.print(a[i]+" ");
		}
		
	}

}
