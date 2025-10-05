package TestNGFirstProject_Data;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert_Classs {
	
	
	
	@Test
	public void softAssert()
	{
		
		SoftAssert Object=new SoftAssert();
		
		int a=20;
		int b=20;
		//System.out.println("Sum= "+(a+b));
		Object.assertTrue(false);
		
		Object.assertEquals(a,b);
	   
		boolean a1=1<2;
	     boolean b2=2>3;
	    Object.assertEquals(a1, b2, "b2 is a wrong statment"); 
	    
	    
	    Object.assertAll();
		
	}

}
