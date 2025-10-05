package OOPS;

public class Admin {
	
	int id;
	String name;
	void accept(int id,String name)
	{
		this .id=id;
		this .name=name;
	}
	void display()
	{
		System.out.println("ID is="+id);
		System.out.println("NAME is="+name);
		
	}
}
class Employe extends Admin
{
	int sal;
	void accept1(int sal)
	{
		this .sal=sal;
	}
	void display1()
	{
		System.out.println("Salary is="+sal);
	}
}
class ContractStaff extends Employe
{
	String EmpName;
	void accept2(String EmpName)
	{
		this.EmpName=EmpName;
	}
	void display2()
	{
		System.out.println("Employee type is="+ EmpName);
	}
}


