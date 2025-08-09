package StringPro;

public class CountNumOfWords
{
	public static void main(String[] args)
	{
		String s="java is a simple lang";
		char[] ch=s.toCharArray();
		int count=1;
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==' ')
			{
				count++;
				
			}
		}
		System.out.println("number of words are"+"--->"+count);
	}

}
