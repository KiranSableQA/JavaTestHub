package Pa_011_Looping_Iterative_Statements;

public class WL_09_Reverse_A_number {

	public static void main(String[] args) {
		int num = 546, rev=0;

		while(num !=0) 
		{
			rev = rev * 10 + num % 10;
			num = num / 10;
		}
		System.out.println("Reverse = " + rev);
	}

}
