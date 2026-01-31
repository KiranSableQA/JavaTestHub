package Pa_06_Ternary_Operator;

public class Ex_002_Max_no {

	public static void main(String[] args)
	{
		  int n1 = 10;
	        int n2 = 500;
	        int n3 = 30;

	        int max = (n1 > n2) 
	                    ? (n1 > n3 ? n1 : n3) 
	                    : (n2 > n3 ? n2 : n3);

	        System.out.println("Maximum number is: " + max);

	}

}
