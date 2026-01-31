package Pa_06_Ternary_Operator;

public class Ex_003_Adult_Minor_Senior {

	public static void main(String[] args)
	{
		int age =60;

		String result = (age<18)
				?"Minor"
						:(age<60 ? "Adult":"Senior");

		System.out.println("Person is" + " " +result);
	}

}
