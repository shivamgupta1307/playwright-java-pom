package Somu;
//Write a program to check a number is odd even.
import java.util.Scanner;

public class OddOrEvenNumber {

	public static void main(String[] args) {
		int a;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number:");
		a=sc.nextInt();
		/*if(a%2==0)
			System.out.println("Even");
		else
			System.out.println("Odd");
		*/
		if(a>0)
			System.out.println("Positive Number:");
		else if(a<0)
			System.out.println("Negative Number:");
		else
			System.out.println("Number is Zero");
     
	}

}
