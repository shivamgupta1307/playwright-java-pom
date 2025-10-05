package Shivam;
import java.util.Scanner;
public class WhileloopPalindrome {

	public static void main(String[] args) {
	int n,rev=0,z;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Numer");
	n=sc.nextInt();
	z=n;
	while(n>0) {
		rev=(rev*10)+n%10;
				n=n/10;
	}
	if(rev==z)
		System.out.println("Palindrome");
	else
		System.out.println("Not palindrome");
	}

}

/*
Ex=Dry Run
n=525
z=525 ,rev=0
----------------
rev=(rev*10)+n%10;
(0*10)+5=5
---------------
rev=(rev*10)+n%10;
   =(5*10)+2=52
----------------
rev=(rev*10)+n%10;
    =(52*10)+5=525   
 
 */
 