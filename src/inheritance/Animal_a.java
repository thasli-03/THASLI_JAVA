package inheritance;

class Animal_a1{
	void eat() {
System.out.println("Animal is eating");
}
}
class Dog_a extends Animal_a1{
	void bark() {
		System.out.println("Dog is barking...");
	}
}
class Puppy_a extends Dog{
	void weep() {
		System.out.println("Puppy is weeping...");
	}
}
public class Animal_a{
	public static void main(String[]args) {
 Puppy_a puppy =new Puppy_a();
		puppy.eat();
		puppy.bark();
		puppy.weep();
	}	 
	
}