package Assig_1;

import java.util.Scanner;

public class SamllestNumber {
	public static void main(String args[]) {
		int a, b, c;
		Scanner sca=new Scanner(System.in);
		System.out.println("enter first number");
		a=sca.nextInt();
		System.out.println("enter second number");
		b=sca.nextInt();
		System.out.println("enter second number");
		c=sca.nextInt();
		if(a<b && a<c) {
			System.out.println("a is smallest");
		}
		else if (b<a && b<c) {
			System.out.println("b is smallest");
		}else {System.out.println("c is smallest");}
		
	}		
}


