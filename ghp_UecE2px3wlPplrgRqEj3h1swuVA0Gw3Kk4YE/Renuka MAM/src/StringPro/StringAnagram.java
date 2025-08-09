package StringPro;

public class StringAnagram 
{
	public static void main(String[] args)
	{
		String s1="hello";
		char[] ch = s1.toCharArray();
		
		String s2="elloh";
		char ch2[]=s2.toCharArray();
		
		boolean b=true;
		
		for(int i=0;i<ch.length;i++)
		{
			char x = s1.charAt(i);
			
			for(int j=0;j<ch2.length;j++)
			{
				char y=s2.charAt(j);
				
				if(x==y)
				{
					b=true;
				}
				else
				{
					b=false;
					
				}
			}
			
		}
		if(b==true)
		{
			System.out.println("its an anagram");
		}
		else
		{
			System.out.println("its not a anagram");
		}
		
		
	}

}
