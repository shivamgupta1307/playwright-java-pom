package OOPScon;

public class Student1 {
	 int a,b;
	 Student1 ()
	 {
		a=0; 
		b=0;
	 }
	 Student1(int x,int y)
	 {
		 a=x;
		 b=y;
	 }
	 void input()
	 {
		 a=20;
		 b=30;
	 }
	 void display()
	 {
		 System.out.println("a= "+a +"b= "+b);
	 }
	 void output()
	 {
		 int c;
		 System.out.println("Addition= "+(a+b));
	 }
	 public static void main(String args[])
	 {
		 Student1 obj= new Student1();
		 obj.input();
		 obj.display();
		 obj.output();
	 }
	
		
		
	
	

}
