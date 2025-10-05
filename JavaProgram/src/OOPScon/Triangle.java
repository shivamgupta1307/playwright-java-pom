package OOPScon;

public class Triangle implements Polygon  {
	
	public static void main(String[] args) {
		Triangle t1 = new Triangle(2, 3, 4);

		// calls the method of the Triangle class
		      t1.getarea();

		// calls the method of Polygon
		      t1.getPerimeter(2, 3, 4);
		   }
	
	
	private int a,b,c;
	private double S,area;
	 Triangle (int a,int b, int c)
	{
		this .a=a;
		this .b=b;
		this .c=c;
	}
	 public void getarea()
	 {
		 S=(double)(a+b+c)/2;
		 area=Math.sqrt(S*(S-a)*(S-b)*(S-c));
		 System.out.println("Area :"+area);
	 }

	
	 
}


	

	

