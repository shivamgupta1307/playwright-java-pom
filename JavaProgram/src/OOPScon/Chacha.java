package OOPScon;

public interface Chacha {
	void getdata();
	
	default void getarea(int...sides) {
		int perameter=0;
		for(int side:sides)
		{
			perameter += side;
		}
		System.out.println("Perameter="+perameter);
		
	}
	
		
	

}
