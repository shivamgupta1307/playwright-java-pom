package TestNGClass;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert_Class {
	
	SoftAssert softassert=new SoftAssert();
	
	@Test
	public void verify()
	{
		int i=23,j=45;
		System.out.println("SUM is"+(i+j));
		softassert.assertTrue(true);
      
		
		boolean b1=1<2;
		boolean b2=2>3;
		softassert.assertEquals(b2,b1,"b2 is worng statment");
	 softassert.assertAll();
		
	}

}
