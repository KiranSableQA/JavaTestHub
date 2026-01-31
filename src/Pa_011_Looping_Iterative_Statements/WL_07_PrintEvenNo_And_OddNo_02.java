package Pa_011_Looping_Iterative_Statements;

public class WL_07_PrintEvenNo_And_OddNo_02 {

	public static void main(String[] args) {
		
		int i=1;
		while (i<=10) 
		{
			if (i%2==0) 
			{
				System.out.println(i + " Even No");
			} 
			else 
			{
				System.out.println(i + " Odd No");
			}
			i++;
		}
	}

}
