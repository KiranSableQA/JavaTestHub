package Pa_010_Conditional_Statements_if.Nested;

public class Ex_02_LargeNo {

	public static void main(String[] args) 
	{
		int a=10;
		int b=20;
		int c=5;	


		if (a>b && a>c) 
		{
			System.out.println(" a is large no");
		} 
		else if (b>a && b>c) 
		{
			System.out.println(" b is large no");
		}
		else 
		{
			System.out.println(" c is large no");
		}

	}		

}	
