package StringPro;

public class TrimMethod
{
	public static void main(String[] args)
	{
		String s="   mounika akki  ";
		
//		String t = s.trim();
//		System.out.println(t);
		
		
		int st=0;
		int en=s.length()-1;
		
		for(int i=0;i<=s.length()-1;i++)
		{
			if(s.charAt(st)==' ')
			{
				st++;
			}
			if(s.charAt(en)==' ')
			{
				en--;
			}
		}
		for(int i=st;i<=en;i++)
		{
			System.out.print(s.charAt(i));
		}
		
		
		
	}

}
