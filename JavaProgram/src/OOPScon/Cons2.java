package OOPScon;

public class Cons2 {
   int a,b;
   Cons2()
   {
	   a=0;
	   b=0;
   }
   Cons2(int x,int y)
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
	   System.out.println("a=" +a +"b=" +b);
   }
   void output()
   {
	   int c;
	   c=a+b;
	   System.out.println("Addition="+c);
   }
   public static void main(String args[])
   {
	   Cons2 obj=new Cons2();
	   obj.input();
	   obj.display();
	   obj.output();
   }
	
}
