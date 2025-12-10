package basic;

import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER YOUR SURNAME");
		char surname=sc.next().charAt(0);
		//sc.nextline();
		System.out.println("ENTER YOUR NAME");
		String name = sc.nextLine();
		System.out.println("ENTER YOUR AGE ");
		int age = sc.nextInt();
		System.out.print("ENTER THE FLOAT VALUE");
		float f=sc.nextFloat();
		System.out.print("ENTER THE DOUBLE VALUE");
		double d= sc.nextDouble();
		System.out.println("ENTER A SHORT VALUE");
		short s1= sc.nextShort();
		System.out.println("ENTER A BYTE VALUE");
		byte b=sc.nextByte();
		}// TODO Auto-generated method stub

	}


