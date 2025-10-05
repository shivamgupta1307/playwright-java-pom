package RamKiJava;
import java.io.FileWriter;
import java.io.IOException;
//Write a program to check whether a number is divisible by 5 and 11 or not
import java .util.Scanner;
public class FirSeJava {

	public static void main(String[] args) 
	{ 
		try
	    {
	     FileWriter myWriter=new FileWriter("D:\\file2.txt");
	     myWriter.write("Welcome to Java File Handling.");
	    myWriter.close();
	    System.out.println("File Created Successfully.");
	    }
	     catch(IOException e)
	     {
	    System.out.println("An error occurred.");
	    e.printStackTrace(); 

	     }
		
		
	}

}
