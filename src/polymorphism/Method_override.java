package polymorphism;
class Animal {
String name="animal";
public void sound () {
	System.out.println("make sound");
}
}
class Dog extends Animal{
	String name="Dog";
	public void sound()	{
	super.sound();
	System.out.println("Dog barks");
	}
	void printInfo() {
		System.out.println("parent name:"+ name);
		super.sound();
		System.out.println("child name:"+name);
		sound();
	}
}
public class Method_override{
		public static void main(String[] args) {
	Dog dog =new Dog();
	dog.sound();
	dog.printInfo();
	
		

	}

}
