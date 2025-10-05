package ClassORObject;
import java.util.Scanner;
public class ReverseNumberPro {
	int n;
	
		void getdata(int i)
		{
		n=i;	
        }
		void putdata()
		{
			int rev=0;
			while(n>0)
			{
				rev=(rev*10)+n%10;
				n=n/10;
			}
			System.out.println("Reverse Number="+rev);
		}
		public static void main(String arg[])
		{
			int m;
			ReverseNumberPro aa=new ReverseNumberPro();
			Scanner Sc=new Scanner(System.in);
			System.out.println("Enter Number to find reverse:");
			m=Sc.nextInt();
			aa.getdata(m);
			aa.putdata();
		
			
			
		}
		

}
