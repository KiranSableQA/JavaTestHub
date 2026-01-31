package Session05;

public class Ex_04_CountNoEvenAndOdd {
	 public static void main(String[] args) {

	        int num = 23456;
	        int evenCount = 0;
	        int oddCount = 0;

	        while (num != 0) {
	            int digit = num % 10;

	            if (digit % 2 == 0) {
	                evenCount++;
	            } else {
	                oddCount++;
	            }

	            num = num / 10;
	        }

	        System.out.println(evenCount + " even " + oddCount + " odd");
	    }
}
