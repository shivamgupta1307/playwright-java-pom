package OOPScon;

public class Reverse {
	int roll ;
	String Sname;
	static String clgname="abc";
	Reverse (int x, String y)
	{
	 roll=x;
	 Sname=y;
	}
	void putdata()
	{
		System.out.println("Roll No." +roll + " Student Name " +Sname +" college name " +clgname);
		}
	static void clgname()
	{
		clgname="XYZ";
	}
	public static void main(String args[])
	{Reverse aa=new Reverse(101,"shivam");
		Reverse bb=new Reverse(102,"pavas");
		aa. putdata();
	    bb.putdata();
	    Reverse.clgname();
	    aa.putdata();
	    bb.putdata();
	    
	}
	
	}


