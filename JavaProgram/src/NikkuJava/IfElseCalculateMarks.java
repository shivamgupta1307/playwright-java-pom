package NikkuJava;
// to pass student by grace if the entered subject mark is >28 and <33 otherwise same mark 
import java.util.Scanner;
public class IfElseCalculateMarks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		
		int mark,G;
		mark=sc.nextInt();
		if(mark>28 && mark<33)
		{
			G=33-mark;
			mark=mark+G;
			System.out.println("Grace marks is "+G);
			
		}
		System.out.println("mark is"+mark);
		
		
		
	}

}
