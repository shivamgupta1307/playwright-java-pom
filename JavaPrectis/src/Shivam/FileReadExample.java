package Shivam;
import java.io.*;


public class FileReadExample {

	public static void main(String[] args) throws IOException {
		File f=new File("D://somu.txt");
		FileReader fw=new FileReader(f);
		BufferedReader br=new BufferedReader(fw);
		String s=" shivam ";
		String s1="";
		While((s1=br.readLine())!=null);
		{
			s=s+s1+"\n";
		
		}
		System.out.println(s);
		fw.close();

	}

	private static void While(boolean b) {
		// TODO Auto-generated method stub
		
	}

}
