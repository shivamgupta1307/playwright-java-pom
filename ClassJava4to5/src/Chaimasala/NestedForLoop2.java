package Chaimasala;

public class NestedForLoop2 {

	public static void main(String[] args) {
	int n=5,i,j,k;
	for(i=1;i<=n;i++)
	{
		for(j=1;j<=n-i;j++)
			System.out.print(" ");
		{
		 for(k=1;k<=i;k++)
			 System.out.print("*");
		}
		System.out.println();
		
	}
	
	
	}

}


/*
  
 
*****
****
***
**
*

55555
4444
333
22
1



*/