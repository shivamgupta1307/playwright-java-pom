package TestNGClass;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Hardassert_VS_Softassert {
	
	@Test
	public void Hardassert()
	{
		System.out.println("This is Hardassert testcase 1st");
		Assert.assertTrue(true);
		
		System.out.println("This is Hardassert testcase 2nd");
		Assert.assertTrue(false);
		
		System.out.println("This is Hardassert testcase 3rd");
		Assert.assertTrue(true);
	}

	
	@Test
	public void Softassert()
	{  
		SoftAssert softassert=new SoftAssert();
	
		System.out.println("This is Softassert testcase 1st");
		softassert.assertTrue(true);
		
		System.out.println("This is Softassert testcase 2nd");
		softassert.assertTrue(false);
		
		System.out.println("This is Softassert testcase 3rd");
		softassert.assertTrue(true);
		
		softassert.assertAll();
	
	}
}
