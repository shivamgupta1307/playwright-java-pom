package ClassOrObject;
import java.util.Scanner;
public class Class {
	int a,b;
	void getdata()
	{
	  	Scanner sc=new Scanner(System.in);
	  	System.out.println("Enter first Number :");
	  	a=sc.nextInt();
	  	System.out.println("Enter second Number :");
	  	b=sc.nextInt();
	}
	void putdata()
	{
		System.out.println("Addition :"+(a+b));
	}
}
/*
public static void main(String args[])
{
	Class aa=new Class();
	aa.getdata();
	aa.putdata();
}	
}*/