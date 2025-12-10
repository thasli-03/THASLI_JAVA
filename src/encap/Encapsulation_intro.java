package encap;
class student{
	private int age =10;
	int age2=28;
	public int getAge() {
		return age;
	}
	public void setAge(int newAge) {
		age=newAge;
	}
}

public class Encapsulation_intro {
public static void main(String[] args) {
		student s=new student();
		student B=new student();
		System.out.println(s.age);
		System.out.println(s.age2);
		s.setAge(20);
B.setAge(200);
System.out.println(s.getAge());
student s1=new student();
System.out.println(B1.getAge());
System.out.println(s1.getAge());
}

}
