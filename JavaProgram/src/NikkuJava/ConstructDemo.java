package NikkuJava;


public class ConstructDemo {

	public ConstructDemo()
	{
		System.out.println("I am in the Construct lecture");
		//
	}
	public void getdata()
	{
		System.out.println("I am the method");
	}
	
	public static void main(String[] args) {
    
		ConstructDemo cd=new ConstructDemo();
		//compiler will call implict constructor if you have not defined 
	}

}
