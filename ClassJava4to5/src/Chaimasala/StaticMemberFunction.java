package Chaimasala;

public class StaticMemberFunction {
	
	int roll;
	String Sname;
	static String clgName="Shiva concept";
	StaticMemberFunction(int x,String y)
	{
		roll=x;
		Sname=y;
		
	}
   void display()
   {
	   System.out.println("Roll Number="+roll +"Student name= "+Sname +" clgName= "+clgName);
   }
 
   static void input()
   {
	   clgName="RGPV";
   }
	
	

	public static void main(String[] args) {
		StaticMemberFunction dd=new StaticMemberFunction(1001,"Pavas");
	StaticMemberFunction aa=new StaticMemberFunction(1002,"neha");
		
		dd.display();
		aa.display();
		
		StaticMemberFunction.input();
	//	StaticMemberFunction ss=new StaticMemberFunction(1001,"Anjali");
		//StaticMemberFunction ee=new StaticMemberFunction(1002,"Shivani");
		
		dd.display();
		aa.display();
	}

}
