package Array;

import java.util.Stack;

public class SecondLargestEleInArray 
{
	public static void main(String[] args) 
	{
		String s="[({})]";
		char[] cht=s.toCharArray();
		Stack<Character> st = new Stack<Character>();
		
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			
			if(ch=='(' || ch=='{' || ch=='[')
			{
				st.push(ch);
			}
			if(st.isEmpty())
			{
				System.out.println("String is not balanced");
				break;
			}
			char ch1;
			switch(ch)
			{
			case ')':
			{
				ch1=st.pop();
				if(ch1=='{' || ch1=='[')
				{
					System.out.println("String is balanced");
					break;
				}
			}
			case ']':
			{
				ch1=st.pop();
				if(ch1=='{' || ch1=='(')
				{
					System.out.println("String is balanced");
					break;
				}
			}
			case '}':
			{
				ch1=st.pop();
				if(ch1=='(' || ch1=='[')
				{
					System.out.println("String is balanced");
					break;
				}
			}
		}
		
		
		
		
	}

}
