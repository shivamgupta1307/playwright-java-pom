package Nishi;

public interface ProGram {
	
	void getshow();
	default void getperimeter(int...Sides) 
	{
	   int 	perimeter =0;
	   for(int side:Sides)
	   {
		  perimeter +=side; 
	   }
	   System.out.println("Perimeter="+perimeter);
		
	}
	

}
