package ArrayExample;
import java.util.Scanner;
public class SumValues2 {

	public static void main(String[] args) {
	
	int[]a=new int[10];
	int sum=0;
	for(int i=0;i<10;i++)
	{
		Scanner intput=new Scanner(System.in);
		System.out.printf("Element of a [%d] :",i);
		a[i]=intput.nextInt();
		
	}
	
		for(int i:a)
			sum+=i;
		System.out.println("Sum values of array:"+sum);
			
	
	
	}

}
