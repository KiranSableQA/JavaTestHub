package Session05;

public class Ex_03_Count_Number_of_Digits {

	  public static void main(String[] args) {

	        int num = 423426;
	        int count = 0;

	        while (num != 0)
	        {
	            num = num / 10;
	            count++;
	        }

	        System.out.println("Number of digits = " + count);
	    }

}
