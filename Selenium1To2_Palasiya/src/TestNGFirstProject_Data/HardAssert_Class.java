package TestNGFirstProject_Data;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert_Class {
	
	
	@Test
	public void HardAssert()
	{
	     String A="this is java";
	     String B="this is java";
	     Assert.assertEquals(A, B,"Not matching statment");
	     
		
	     
	     boolean a=1<2;
	     boolean b=2>3;
	    // Assert.assertEquals(a, b);
	     Assert.assertTrue(a!=b," b is wrong Statment ");
		
	}

}
