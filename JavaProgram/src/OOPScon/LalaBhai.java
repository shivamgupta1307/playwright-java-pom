package OOPScon;

public class LalaBhai implements Chacha{

	public static void main(String[] args) {
		
    LalaBhai t= new LalaBhai(2,3,4);
      t.getdata();
      t.getarea(2,3,4);
    
	}
	
	
	 
	


	private int a,b,c;
	 private double S,area;
	 LalaBhai(int a,int b,int c)
	 {
		 this .a=a;
		 this .b=b;
		 this .c=c;
	 }
	 public void getdata()
	 {
		 S=(double)(a+b+c)/2;
		 area=Math.sqrt(S*(S-a)*(S-b)*(S-c));
		 System.out.println("Area:"+area);
	 }
}
