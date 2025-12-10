
public class Operator {

	public static void main(String[] args) {
		int a=3,b=4;
		System.out.println("Arithmetic operation:");
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a/b="+(a/b));
        System.out.println("a*b="+(a*b));
        System.out.println("a%b="+(a%b));
        System.out.println("\n Relational operators:");
        System.out.println("a==b:"+(a==b));
        System.out.println("a!=b:"+(a!=b));
        System.out.println("a<b:"+(a<b));
        System.out.println("a>b:"+(a>b));
        System.out.println("a>=b:"+(a>=b));
        System.out.println("a<=b:"+(a<=b));
        boolean x= true,y= false;
        System.out.println("\n Logical Operators:");
        System.out.println("x&&y:"+(x&&y));
        System.out.println("x||y:"+(x||y));
        System.out.println("!x:"+(!x));
        System.out.println("\n Bitwise operator:");
        System.out.println("a&b="+(a&b));
        System.out.println("a|b="+(a|b));
        System.out.println("a^b="+(a^b));
        System.out.println("~a="+(~a));
        System.out.println("a<<2="+(a<<2));
        System.out.println("a>>2="+(a>>2));
        int c=8;
        System.out.println("ln Assignment operator:");
        c+=5;System.out.println("c+=5->"+c);
        c-=3;System.out.println("c-=3->"+c);
        c*=2;System.out.println("c*=2->"+c);
        c/=4;System.out.println("c/=4->"+c);
        c%=3;System.out.println("c%=3->"+c);
        System.out.println("ln Unary operator: ");
        int d=2;
        int e=7;
        System.out.println("+a="+d);
        System.out.println("-b="+e);
        System.out.println("++a="+(++d));
        System.out.println("++a="+(++d));
        System.out.println("++a="+(d++));
        System.out.println("--b="+(--e));
        System.out.println("--b="+(e--));
        System.out.println("ln Ternary Operator:");
        String result=(a>b)?"a is greater":"b is grreater";
        System.out.println("Result:"+result);
	}      
	}

