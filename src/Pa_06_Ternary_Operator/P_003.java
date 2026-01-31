package Pa_06_Ternary_Operator;

public class P_003 {

	public static void main(String[] args) {
		// Nested Ternary
		// result = condition1 ? expression1 : (condition2 ? expression2 : expression3);

		int number = 26;

		String result = (number >18) ? (number > 25 ? "In Goa, You can drink" : "You can't Drink in Goa"): "You are Underage";

		System.out.println(result);


	}

}
