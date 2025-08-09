package StringPro;

import java.util.Arrays;

public class RverseOnlyOneWord 
{
	public static void main(String[] args) 
	{
		String n="mam is good";
		String[] a = n.split(" ");
		
		for(int i=0;i<=a.length-1;i++)
		{
			String st=a[i];
			String rev="";
			for(int j=st.length()-1;j>=0;j--)
			{
				rev=rev+st.charAt(j);
			}
			 a[i]=rev;
		}
		
		System.out.println(Arrays.toString(a));
	
	}
	

}
