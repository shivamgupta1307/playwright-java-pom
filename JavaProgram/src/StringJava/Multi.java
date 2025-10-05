package StringJava;

public class Multi
{
	public static void main (String args[])
	{
		Contractstaff bb=new Contractstaff();
	    bb.accept(20,"pavas");
	    bb.display();
	    bb.getsal(15000);
	    bb.display1();
	    bb.getemptype("Contrect basd");
	    bb.display2();
	    bb.accept(10,"niraj");
	    bb.display();
	    bb.getsal(17000);
	    bb.display1();
	    
	    
	}
}



class Addmin
{
  int id;
  String name;
  
	  void accept(int id,String name)
	  {
		this.id=id;
		this .name=name;
	  }
	  void display()
	  {
		  System.out.println(" Id is "+id);
		  System.out.println("Name is "+name);
	  }
  
	
	
	
}
class EmployeeSal extends Addmin
{
	int sal;
	void getsal(int sal)
	{
		this .sal=sal;
	}
	void display1()
	{
		System.out.println("Salary is "+sal);
	}
	
	
}
class Contractstaff extends EmployeeSal
{
	String emptype;
	void getemptype(String emptype)
	{
		this.emptype=emptype;
	}
	void display2()
	{
		System.out.println("Employee Type "+emptype);
	}
     
}




