package OOPScon;

public class Admin {
	
	int id;
	String name;
	void accept(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	void display()
	{
		System.out.println("Id is " +id);
		System.out.println("name is " +name);
	}
	}
class Employee extends Admin
{
	int sal;
	void accept1(int sal)
	{
		this.sal=sal;
	}
	void display1()
	{
		System.out.println("Salary is " +sal);
	}
	
		
	}




	
	
	
	




