package String;
import java.util.Scanner;
public class Stringfirst {

	public static void main(String[] args) {
		String s1="Java is best program";
		String s2="This book in java";
		char arr[]= {'s','h','i','v','a','c','o','n','c','e','p','t'};
		String s3=new String(arr);
		int len;
		len=s2.length();
		System.out.println(len);
		System.out.println(s1+"\n"+s2);
		for(int i=0;i<len;i++)
			System.out.println(s2.charAt(i));
		
		System.out.println("String is upercase="+s1.toUpperCase());
		System.out.println("String is lowercase="+s1.toLowerCase());

	}

}
