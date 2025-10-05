package IfElseProgram;
import java.util.Scanner;
public class StarPrinting {

	public static void main(String[] args) {
		int a[]=new int[10];
		Scanner Sc=new Scanner(System.in);
		for  (int i=0;i<10;i++)
		{
			System.out.println("Enter number :"+i);
			a[i]=Sc.nextInt();
		}
	     for(int i=0;i<10; i++ )
	    	 System.out.println(a[i]);
		
	}

}
