package IfElseProgram;

public class IfElsePro {

	public static void main(String[] args) {
		int a=10,b=20,c=30;
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("MaxNumber A");
		}
		else
			System.out.println("MaxNumber c");
		}
		else
			if(b>a)
			{
				if(b>c)
			{
				System.out.println("MaxNumber B");
				
			}
				else
					
				System.out.println("MaxNumber C");
	}
}

}
