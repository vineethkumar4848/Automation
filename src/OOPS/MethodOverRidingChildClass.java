package OOPS;

public class MethodOverRidingChildClass extends MethodOverRidingParentClass{
	public void myMethod() {
		System.out.println("I am a method from child class");
	}

	public static void main(String[] args) {
		
		/* When parent class referance refer to the child class object
		 * then the method of the child class(overriding method) is called.
		 * this we call as runtime polymorphism
		 */
		MethodOverRidingParentClass OBJ = new MethodOverRidingChildClass();
		// It calls the child class method
				OBJ.myMethod();
				/* When parent class referance refer to the parent class object
				 * then the method of the parent class(overriden method) is called.
				 */
				MethodOverRidingParentClass OBJ1 = new MethodOverRidingParentClass();
				// It calls the parent class method
				OBJ1.myMethod();
		

	}

}
