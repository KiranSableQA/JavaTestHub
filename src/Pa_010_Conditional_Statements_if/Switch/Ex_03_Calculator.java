package Pa_010_Conditional_Statements_if.Switch;

public class Ex_03_Calculator {

	public static void main(String[] args)
	{
	 int a =5;
	 int b =10;
	 char op = '/';
	 
	 switch (op) 
	 {
	 case '+': System.out.println("Addition = " + (a+b)); break;  //15
	 case '-': System.out.println("Addition = " + (a-b)); break;  //5
	 case '*': System.out.println("Addition = " + (a*b)); break;  // 50
	 case '/': System.out.println("Addition = " + (a/b)); break;  // 0.5
	 case '%': System.out.println("Addition = " + (a%b)); break; //10
	 }
	 

	}

}
