package Nishi;

import dev.failsafe.Call;

public class CellData implements ProGram {

	public static void main(String[] args) {
        CellData dd=new CellData(2,3,4);
        dd.getshow();
        dd.getperimeter(2,3,4);
	}

	
	  private int a,b,c;
	  private double S,area;
	 CellData(int a,int b,int c)
	 {
		 this.a=a;
		 this.b=b;
		 this.c=c;
	 }
	 public void getshow() {
	
	 
		 S=(double)(a+b+c)/2;
		 area=Math.sqrt(S*(S-a)*(S-b)*(S-c));
	 
	 System.out.println("Area="+area);
	 } 
}
