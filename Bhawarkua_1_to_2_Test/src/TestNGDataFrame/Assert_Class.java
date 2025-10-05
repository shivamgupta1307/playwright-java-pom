package TestNGDataFrame;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert_Class {

	@Test
	public void assertData()
	{
		SoftAssert softassert=new SoftAssert();
	   int a=20;
	   int b=30;
	   
	   System.out.println("Sum= " +(a+b));
	   
	    softassert.assertTrue(true);
	    
	    boolean b1=1<2;
	    boolean b2=2>3;
	    softassert.assertEquals(b1, b2, "b2 is a worand statment");
	    
	    softassert.assertAll();
	    
	}

	

}
