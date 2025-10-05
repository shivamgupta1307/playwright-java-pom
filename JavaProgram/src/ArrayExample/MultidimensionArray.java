package ArrayExample;
import java.util.Scanner;
public class MultidimensionArray {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println(" Enter the cost price :");
	int cp=sc. nextInt();
	System.out.println("Enter the selling price :");
	int sp=sc.nextInt();
	int p,l;
	if(sp>cp)
	{
		p=sp-cp;
		System.out.println("Profit :"+p);
	}
	else if(sp<cp)
	{
		l=cp-sp;
		System.out.println("loss :"+l);
	}
	else
		System.out.println("No profit or No lose");
	
		
		
		
		

	}

}
