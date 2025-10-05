package ClassOrObject;

public class Student {
	int rno;
	String sname;
	
	void accept()
	{
		rno=1001;
		sname="shivam";
	}
	void display()
	{
		System.out.println("Roll no.="+rno);
		System.out.println(" Name is "+sname);
	}
    public static void main(String args[])
    {
    	Student aa=new Student();
    	aa.accept();
    	aa.display();
    }
}
