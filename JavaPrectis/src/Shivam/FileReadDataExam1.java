package Shivam;

import java.io.BufferedReader;
import java.io.File;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileReadDataExam1 {

	public static void main(String[] args) throws IOException {
		Scanner sc=new Scanner(System.in);
		String s="",v="";
		File f=new File("D://somu.txt");
		FileReader fr=new FileReader(f);
		BufferedReader br=new BufferedReader(fr);
		while((s=br.readLine())!=null)
		{
			v=v+s;
		}
		System.out.println(v);
		
		br.close();
		fr.close();

	}

}
