package StringPro;

public class ChangeWordInGivenString 
{
	public static void main(String[] args) 
	{
		String s="java is prog lang";
		
		String a[]=s.split(" ");
	   
		
		for(int i=0;i<a.length;i++)
		{	
			if(a[i].equals("prog"))
			{
				String rep="simple";
				a[i]=rep;
			}
			System.out.print(a[i]+" ");
		}
		
	}

}
