package Pa_05_Type_Casting;

public class P_002_Narrowing_Casting_003 {

	public static void main(String[] args) 
	{
		int course =100;
		float GST =18.45F;
		
		int total= course + (int)GST;
		System.out.println(total);
		
		float total1= (float)course +GST;
		System.out.println(total1);
		
		float total2= (float)course * GST;
		System.out.println(total2);

	}

}
