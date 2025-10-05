package LoopStatment;
import java.util.Scanner;
public class FirstPro {

	public static void main(String[] args) {
	int i,num,fact=1;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the factorial Number ");
	num=sc.nextInt();
	for(i=1;i<=num;i++)
	{
		fact *=i;
	}
	System.out.println("Factorial :-"+fact);
	}
}
