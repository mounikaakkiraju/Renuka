package StringPro;

public class string2 
{
	public static void main(String[] args)
	{
		String s="tom1278@gmail.com";
		
		
		int alpha=0;
		int num=0;
		int sp=0;
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
						
			if((ch>='A'&&ch<='Z') || (ch>='a'&&ch<='z'))
			{
				alpha++;
			}
			else if(ch>='0' && ch<='9')
			{
				num++;
			}
			else
			{
				sp++;
			}
			
		}
		System.out.println(alpha);
		System.out.println(num);
		System.out.println(sp);
		
	}

}
