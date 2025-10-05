package OOPScon;

public class Student {
   int roll;
   String Sname;
   static String clgname="Shiva concept";
   
   Student(int x,String y)
   {
	   roll=x;
	   Sname=y;
   }
   void display()
   {
	   System.out.println("Roll no.=" +roll + " Sudent name=" + Sname + " Clg name=" + clgname);
	   
   }
   public static void main(String args[])
   {
	   Student ss=new Student(101,"Shivam");
	   Student bb=new Student(102,"Neha");
	     ss.display();
	     bb.display();
   }
}
