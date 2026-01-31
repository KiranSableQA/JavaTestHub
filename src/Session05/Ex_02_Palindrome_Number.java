package Session05;

public class Ex_02_Palindrome_Number {

	public static void main(String[] args) {

        int num = 121;
        int original = num;
        int rev = 0;

        while (num != 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }

        if (original == rev) {
            System.out.println("Palindrome number");
        } else {
            System.out.println("Not a palindrome number");
        }
    }

}
