package abstraction.main;

import abstraction.execution.Concrete;

public class JavaApp {
	public static void execution() {
		Concrete.INTERFACE.incompleteMethod();
		
		Concrete.OPERATION.addition(1, 2);
		
		System.out.println(Concrete.MATHS.add(11.11, 22.22));
	}
}
