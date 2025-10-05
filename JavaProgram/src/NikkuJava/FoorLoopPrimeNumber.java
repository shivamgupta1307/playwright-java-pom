package NikkuJava;
import java.util.Scanner;
public class FoorLoopPrimeNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Character");
		char ch = sc.next().charAt(0);
		if(ch>='a'&& ch<='z'|| ch>='A' && ch<='Z')
		{ 
		 System.out.println("This is Alphabet ");
		}
		else
		{
		 System.out.println("This is not Alphabet");
		}
	}

}
