package Shivam;

import java.util.Scanner;

public class BasicLoop {

	public static void main(String[] args) 
	/*	{int i=1;       //initalization
		while(i<=10)  //condition
			System.out.println(i);
		i++;     //updation
	}
*/
	{
		int i,sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		i=sc.nextInt();
		while(i>0)
		{
			sum=sum+i%10;
			i=i/10;
		}
		System.out.println("Sum of digits="+sum);
	}
		
}
