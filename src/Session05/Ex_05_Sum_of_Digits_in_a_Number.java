package Session05;

public class Ex_05_Sum_of_Digits_in_a_Number {
	 public static void main(String[] args) {

	        int num = 1234;
	        int sum = 0;

	        while (num != 0) {
	            sum = sum + num % 10;
	            num = num / 10;
	        }

	        System.out.println("Sum = " + sum);
	    }
}
