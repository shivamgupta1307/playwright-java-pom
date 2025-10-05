package Shivam;

public class Example1 {

	public static void main(String[] args) {
		int year=2020;
		if(((year%4==0)&&(year%100!=0))||(year%400==0))
		{
		System.out.println("It is Leap Year.");
		}
		else
		{
		System.out.println("It is not a Leap Year.");
		}
	
	}

}
