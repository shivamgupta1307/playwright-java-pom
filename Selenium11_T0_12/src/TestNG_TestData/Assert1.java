package TestNG_TestData;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert1 {
	@Test
	public void hardassert()
	{
		String a="java";
		String b="python";
		Assert.assertEquals(a, b);
		
		
		System.out.println("This is hardAssert 1");
		Assert.assertTrue(true);
		
		System.out.println("This is hardAssert 2");
	Assert.fail("failed");
		//Assert.assertTrue(false);;
		
		System.out.println("This is hardAssert 3");
		Assert.assertTrue(true);
	}
	
	@Test
	public void softassert()
	{
		SoftAssert softassert=new SoftAssert();
		
		System.out.println("This is Softassert 1");
		softassert.assertTrue(true);
		
		System.out.println("This is Softassert 2");
		
		softassert.assertTrue(false);
		
		System.out.println("This is Softassert 3");
		softassert.assertTrue(true);
		
		softassert.assertAll();
		
	}

}
