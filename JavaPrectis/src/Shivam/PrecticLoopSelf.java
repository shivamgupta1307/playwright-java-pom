package Shivam;

import java.util.Scanner;
public class PrecticLoopSelf {

	public static void main(String[] args) {
	
		int n,i,add=0;
		  Scanner sc=new Scanner(System.in);
		  System.out.println("Enter Valu of N");
		  n=sc.nextInt();
		  i=1;
		  while(i<=n)
		  {
			  add=add+1;
			  i=i+1;
		  }
		  System.out.println("Addtion:="+add);
     	
	}
}
