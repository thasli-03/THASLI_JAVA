package inheritance;

class Animal1 {
static void eat() {
	System.out.println("Animal is eating....");
}
}
class Dog extends Animal1{
void bark() {
		System.out.println("Dog is barking....");
	}
}
public class Animal {
	public static void main (String[]args) {
		Dog dog =new Dog();
		dog.eat();
		dog.bark();
	}
}