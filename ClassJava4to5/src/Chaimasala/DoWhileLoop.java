package Chaimasala;
import java.util.Scanner;
public class DoWhileLoop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner (System.in);
		int n,rev=0,z;
		System.out.println("Enter number:-");
		n=sc.nextInt();
		z=n;
		while(n>0)
		{
			rev=(rev*10)+n%10;
			n=n/10;
		}
		if(rev==z)
		System.out.println("palindrome");
		else
			System.out.println("Not palindrome");
	}

}
/*
 * n=525
 * z=525
 * rev=(rev*10)+n%10;
 * =(0*10)+5
 * rev=5
 * -------
 * =(5*10)+2
 * rev=52
 * -----
 * =(52*10)+5
 * =520+5
 * =525
 * 
 */



