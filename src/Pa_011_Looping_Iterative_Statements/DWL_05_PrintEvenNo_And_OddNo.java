package Pa_011_Looping_Iterative_Statements;

public class DWL_05_PrintEvenNo_And_OddNo {

	public static void main(String[] args) {
	 
		
		int i =2;
		do {
			
			if (i%2==0) 
			{
				System.out.println(i + " = even no");
				i=i+2;
			} else 
			{
				System.out.println(i + " = odd no");
			}
			
		} while (i<=10);

	}

}
