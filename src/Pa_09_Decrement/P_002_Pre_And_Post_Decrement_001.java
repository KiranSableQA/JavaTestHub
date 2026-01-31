package Pa_09_Decrement;

public class P_002_Pre_And_Post_Decrement_001 {

	public static void main(String[] args) {
		int a =10;
		
//		System.out.println(a-- - a--);
		
//		System.out.println(a-- - a-- - --a - --a);
		              //   10 -  9   -   7 -   6  
		
		
//		System.out.println(--a - a-- - --a  -  --a);
		                //  9  - 9    -   7 -    6
		
		
//		System.out.println(--a - --a - --a  -  --a);
                           //  9  - 8 - 7 -    6
		
//		System.out.println(--a - a-- - a-- -  --a  - --a - --a - a--);
//                           9 - 9  -  8   -    6  -   5 -   4 -  4 
		
		
		System.out.println(a-- - --a - a-- - a-- -  --a - a-- - --a - --a - a--);
//		                   10  -   8 - 8   -  7  -    5  - 5  -   3  -   2  - 2


		
	}

}
