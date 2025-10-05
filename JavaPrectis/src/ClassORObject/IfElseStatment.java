package ClassORObject;
import java.util.Scanner;
public class IfElseStatment {

	public static void main(String[] args) {
		String s="RamKumar";int len;
		len=s.length();
		String lwr_s=s.toUpperCase();
				System.out.println("The String is :"+s);
		System.out.println("the length of String :"+s.length());
		System.out.println("the length of String :"+len);
		System.out.println("String in upprcase :" +lwr_s);
		for(int i=0;i<len;i++)
		{
			System.out.print(s.charAt(i));
			
		}
		
		
			
	}

}
