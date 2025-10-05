package Shivam;
import java.io.*;


public class FileHendlingExample {
     public static void main(String[]args) throws IOException
	{
	File f=new File("D://hello.txt");	
	 FileWriter fw=new FileWriter(f);
	 fw.write("Hello World");
	 fw.close();
		
	}
     
   /*  {
    	 File f=new File ("D://somu.txt");
    	 FileWriter fw=new FileWriter(f);
    	 fw.write("Somu is best parsion");
    	 fw.close();
     }*/
	
}
