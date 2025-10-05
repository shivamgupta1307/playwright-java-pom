package StringJava;
import java.util.Scanner;
public class Palindram {

	public static void main(String[] args) {
		String s=new String();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		s=sc.nextLine();
		
		int i, count=1;
		for(i=0;i<s.length();i++)
		{
			if(s.charAt(i)==' '&& s.charAt(i+1)!=' ')
			{
				count=count+1;
			}
		}
			System.out.println("Total Word "+count);
		

	}

}
