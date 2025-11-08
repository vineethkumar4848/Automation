package CoreJava;

public class Operators {

	public static void main(String[] args) {
		//Arithmetic Operations
		int a=20;
		int b=40;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		//Comparison Operators
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a!=b);
		System.out.println(a==b);
		
		//Logical Operators
		boolean P=true;
		boolean Q=false;
		System.out.println(P&&Q);
		System.out.println(P||Q);
		System.out.println(!P);
		System.out.println(!Q);
		
		//Incremental and Decremental Operators
		int i=10; 
		i++;
		System.out.println(i); //11
		i--;
		System.out.println(i); //10
		i+=5;
		System.out.println(i); //15
		++i;
		System.out.println(i); //16
		i=i+5;
		System.out.println(i); //21
		i-=1;
		System.out.println(i); //20
	}

}
