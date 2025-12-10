package oops;
 abstract class ele {
	 int a=10;
	 abstract void meth();
	 abstract void meth2();
	 void me() {
		 System.out.println("normal");
	 }
	 }
abstract class Animal{
	abstract void Sound();
	void eat() {
		System.out.println("the animal eats");
	}
}
class dog extends Animal{
	void Sound() {
		System.out.println("dog barks");
	}
}
public class Absraction{
	public static void main (String[]args) {
		Animal a=new dog();
		a.Sound();
		a.eat();
	}
}