package OOPScon;

public class College {
     int roll;
     String Sname;
     static String clgname="ABC";
     College (int x,String y)
     {
    	 roll=x;
    	 Sname=y;
     }
     void display()
     {
    	 System.out.println("Roll =" +roll +"Student name "+Sname +"College name "+clgname);
     }
     static void clgname()
     {
    	 clgname="XYZ";
     }
    public static void main(String args[])
    {
    	College aa=new College(1001,"Shivam");
    	College bb=new College(1002,"Pavas");
    	aa.display();
    	bb.display();
    	College.clgname();
    	aa.display();
    	bb.display();
    }
	
}
