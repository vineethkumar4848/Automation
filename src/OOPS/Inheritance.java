package OOPS;
class Animal{
	void eat() {
		System.out.println("Animal is Eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog is barking");
	}
}
public class Inheritance {

	public static void main(String[] args) {
	Dog Obj = new Dog();
	Obj.eat();
	Obj.bark();
		

	}

}
