package Chaimasala;

public class NestedForLoop {

	public static void main(String[] args) {
		int n=5,i,j;
		for(i=1;i<=n;i++)    // 1+i=4
		{
			for(j=1;j<=i;j++)
			{
				System.out.print("1");
			}
			System.out.println();
		}

	}

}
/*
 
  *                *
  **              **
  ***            ***
  ****          ****
  *****        *****
  ------
  1
  22
  333
  4444
  55555
  -----------
  1
  12
  123
  1234
  12345
  
  
*/