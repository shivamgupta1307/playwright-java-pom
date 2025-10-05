package ARRAY;

import java.util.Arrays;

public class FirstARRAY {


	public static void main(String[] args) {
		int arr[]= {20,50,80,40,2,5,6,9,1,3};
		System.out.println("orignal Array=" +Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.println("Short Array="+Arrays.toString(arr));

	}

}
