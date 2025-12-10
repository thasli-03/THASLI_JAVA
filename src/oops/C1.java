package oops;
 class C2 {
	C2(){	
	System.out.println("constructor");
	}
    C2(int a){
    	System.out.println("constructor"+a);
    }
   void M1() {
	System.out.println("class 1");
}
 }
	
	public class C1 {
	public static void main(String[] args) {
	C2 obj=new C2(5);
	C2 obj1=new C2();
	}

}
