package polymorphism;
class Poly{
void display() {
	System.out.println("simple function");
}
void display(int a) {
	System.out.println(a);
}
void display(int a,int b) {
	if (a<b) {
		System.out.println(a);
	}
	else {
		System.out.println(b);
	}
}
 }
 public class Method_overload{
	public static void main(String[] args) {
		System.out.println("METHOD OVERLOADING");
		Poly obj=new Poly();
obj.display();
obj.display(5);
obj.display(22,8);
	}
 }
