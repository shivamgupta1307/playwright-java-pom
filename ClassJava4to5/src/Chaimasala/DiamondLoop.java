package Chaimasala;

public class DiamondLoop {

	public static void main(String[] args) {
	  int n=5,i,j,k;
	  for(i=1;i<=n;i++)
	  {
		  for(j=1;j<=n-i;j++)
		  {
			  System.out.print(" ");
		  }
		  for(k=1;k<=2*i-1;k++)
		  {
			  System.out.print("*");
		  }
		  System.out.println();
	  }
	  
n=n-1;//5-1=****-1=***-1=**-1=*
for(i=1;i<=n;i++)
{
	  for(j=1;j<=i;j++)
	  {
		  System.out.print(" ");
	  }
	  for(k=1;k<=2*(n-i)+1;k++)
	  {
		  System.out.print("*");
	  }
	  System.out.println();
}


	}

}
    
