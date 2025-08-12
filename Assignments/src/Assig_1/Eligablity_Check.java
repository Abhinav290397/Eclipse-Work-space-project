package Assig_1;

import java.util.Scanner;

public class Eligablity_Check {
	public static void main(String args[]) {
		int a,x=0;
		Scanner sca=new Scanner(System.in);
		System.out.println("enter 0 for girl OR 1 for boy");
		a=sca.nextInt();
		if(a==0) {
			System.out.println("enter girl's age");
			x=sca.nextInt();
			if(x>=18) {
				System.out.println("eligible");}
				else System.out.println("Not eligible");}
			
		else if(a==1) {
			System.out.println("enter boy's age");
		    x=sca.nextInt();}
		    if(x >=20) {
			System.out.println("eligible");}
			else {System.out.println("Not eligible");}
		}
	}
	
