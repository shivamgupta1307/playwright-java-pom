package ProgramJava;
import java.util.Scanner;
public class ScannerClass 
{

	public static void main(String[] args) 
	{
		
		char ch;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the char=");
		ch=sc.next().charAt(0);
		
		if(ch>='a'&& ch<='z'||ch>='A'&&ch<='Z')
		{
			System.out.println("this is a alphabet");
		}
		else
		{
			System.out.println("this is not alphabet");
		}
	}

}
