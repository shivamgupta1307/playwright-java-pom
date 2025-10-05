package StringPro;
import java.util.Scanner;
public class StringLength {

	public static void main(String[] args) {
  String S=new String();int len,i;
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter String :");
		S=sc.nextLine();
		len=S.length();
		System.out.println("The String is: "+S);
		System.out.println("The length of the String is :"+len);
		for(i=0;i<len;i++)
			System.out.println(S.charAt(i));

	}

}
