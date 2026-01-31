package Pa_010_Conditional_Statements_if.Switch;

import java.lang.classfile.instruction.SwitchCase;

public class Ex_01_WeekName {

	public static void main(String[] args) 
	{
		int weekno=18;
		switch (weekno) 
		{
		case 1: System.out.println("Sunday");   break;
		case 2: System.out.println("Monday");   break;
		case 3: System.out.println("Tuesday");  break;
		case 4: System.out.println("Wednesday");break;
		case 5: System.out.println("Thursday");break;
		case 6: System.out.println("Friday");break;
		case 7: System.out.println("Saturday");break;
		default: System.out.println("Invalid Week No");
		}
	}
}