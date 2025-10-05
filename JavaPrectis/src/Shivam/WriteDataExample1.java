package Shivam;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteDataExample1 {

	public static void main(String[] args) throws IOException {
		Scanner sc=new Scanner(System.in);
		String s;
		System.out.println("Enter file content");
		s=sc.nextLine();
		
		File f=new File("D://hello.txt");
		if(!f.exists())
		{
			f.createNewFile();
		}
		FileWriter fw=new FileWriter(f,true);
		BufferedWriter bw=new BufferedWriter(fw);
		bw.newLine();
		bw.write(s);
		bw.close();
		fw.close();

	}

}
