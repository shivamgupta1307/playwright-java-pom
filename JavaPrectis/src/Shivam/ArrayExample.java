package Shivam;

import java.util.Scanner;

public class ArrayExample {

	public static void main(String[] args) {
		int []arr=new int[5];
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter5numbers");
			for(int i=0;i<5;i++)
				arr[i]=sc.nextInt();
		}
		for(int i=0;i<5;i++)
         System.out.println("arr["+i+"]="+arr[i]);
	}

}
