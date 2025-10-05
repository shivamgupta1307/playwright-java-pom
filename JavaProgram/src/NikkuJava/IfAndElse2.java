package NikkuJava;
//write a program to find max between three number.

import java.util.Scanner;

public class IfAndElse2 {

	public static void main(String[] args) {
int a,b,c;
Scanner Sc=new Scanner(System.in);
System.out.println("Enter First Number:");
a=Sc.nextInt();
System.out.println("Enter second Number:");
b=Sc.nextInt();
System.out.println("Enter Third Number:");
c=Sc.nextInt();
if(a>b && a<c)
	System.out.println("Max Number="+a);
else if(b>c && b>a)
	System.out.println("Max Number="+b);
else
	System.out.println("Max Number="+c);
		
		}

}
