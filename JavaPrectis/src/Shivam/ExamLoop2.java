package Shivam;
//tebal
import java.util.Scanner;

public class ExamLoop2 {

	public static void main(String[] args) {
		int i=1,n;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter number");
		n=s.nextInt();
		do
		{
			System.out.println(n*i);
			i++;
		}
		while(i<=10);
	}

}
