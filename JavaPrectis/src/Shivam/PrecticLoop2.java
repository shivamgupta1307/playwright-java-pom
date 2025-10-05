package Shivam;
import java. util.Scanner;
public class PrecticLoop2 {

	public static void main(String[] args) {
		
int n,i,add=0;
Scanner sc=new Scanner(System.in);
n=sc.nextInt();
System.out.println("Enter value of N");
i=1;
while(i<=n)
{
	add=add+i;
	i=i+1;
}
System.out.println("addtion="+add);

	}

}
