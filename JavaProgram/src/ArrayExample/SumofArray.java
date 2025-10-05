package ArrayExample;
import java.util.Scanner;
public class SumofArray {

	public static void main(String[] args) {
		int size, i,sum=0;
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter size number :");
		size  =Sc.nextInt();
		int a[]=new int[size];
		for(i=0;i<size;i++)
		{
			System.out.println("Enter no.");
			a[i]=Sc.nextInt();
		}
		for( i=0;i<size;i++)
			sum=sum+a[i];
		System.out.println("Sum="+sum);
       		
	}

}
