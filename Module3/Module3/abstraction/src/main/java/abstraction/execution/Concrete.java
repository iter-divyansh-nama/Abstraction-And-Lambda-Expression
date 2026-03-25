package abstraction.execution;

public class Concrete { 
	public static final Interface INTERFACE = () -> {
		System.out.println("incompleteMethod() of class Concrete");
	};
	
	public static final Operation OPERATION = (int a, int b) -> {
		System.out.println(a + b);
	};
	
	public static final Maths MATHS = (double a, double b) -> {
		return "Addition of "+a+" and  "+b+" is : "+(a + b);
	};
}
