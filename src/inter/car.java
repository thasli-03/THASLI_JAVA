package inter;
interface vehicle{
void start();

default void normal() {
	System.out.println("default");
}
static void n3() {
	System.out.println("static method");
}
 }
 class car implements vehicle {
	 public void start() {
		 System.out.println("car is starting");
	 }
	 public void new1() {
 }
 

	public static void main(String[] args) {
		vehicle v=new car();
		v.start();
		car c=new car();
		c.start();
v.normal();
	}


 }
