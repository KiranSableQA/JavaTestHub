package Pa_05_Type_Casting;

public class P_002_Narrowing_Casting_002 {

	public static void main(String[] args) 
	{

		long phone_no = 98765432101l;
		
		// short s = phone_no;      // Narrowing – implicit  (compile-time error)

		short s = (short) phone_no; // Narrowing – Explicit 
		System.out.println(s);
		

	}

}
