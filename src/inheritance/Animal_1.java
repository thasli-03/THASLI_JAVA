package inheritance;

 class Animal_2 {
	void eat() {
		System.out.println("Animal is eating---");
	}
}
class cat_1 extends Animal_2{
	void meow() {
		System.out.println("Cat is meowing<<<                      ");
	}
}
class Dog_1 extends Animal_2{
	void bark() {
		System.out.println("Dog is barking>>>");
	}
}
	
class Animal_1{
public static void main(String[]args) {
	cat_1 cat=new cat_1();
	cat.eat();
	cat.meow();
	Dog_1 dog =new Dog_1();
	dog.eat();
	dog.bark();
	}
	
}