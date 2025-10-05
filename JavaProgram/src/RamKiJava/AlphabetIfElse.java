package RamKiJava;

import java.util.Scanner;


public class AlphabetIfElse {

	public static void main(String[] args) {
		char ch;
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the Character");
		ch = Sc.next().charAt(0);
		if(ch>='a' && ch<='z' || ch>='A' && ch<='Z' )
		{
			System.out.println("This is Alphabet");
		}
		else
		{
			System.out.println("This is not Alphabet");
		}
		
	}

}
