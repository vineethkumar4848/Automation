package OOPS;

public class CompileTimePolymorphism {

		void myMethod(int a) {
			System.out.println("value of a is " + a);
		}
		
		void myMethod(int a, int b) {
			System.out.println("value of a is " + a + " and value of b is " + b);
			
		}
		 
		void myMethod(String a) {
			System.out.println(a);
		}

		public static void main(String[] args) {
			CompileTimePolymorphism OBJ = new CompileTimePolymorphism();
			OBJ.myMethod(4);
			OBJ.myMethod(10, 4);
			OBJ.myMethod("my name is VINEETH");
			

		}

	}

