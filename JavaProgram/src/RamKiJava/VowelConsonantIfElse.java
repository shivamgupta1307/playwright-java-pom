package RamKiJava;
import java.util.Scanner;
public class VowelConsonantIfElse {

	public static void main(String[] args) {
		char ch;
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a character");
		ch=sc.next().charAt(0);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		{
			System.out.println("This is Vowel");
		}
		else
		{
			System.out.println("This is Consonant");
		}

	}

}
