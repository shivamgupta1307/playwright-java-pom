package TestNG_FramWork;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;

public class HardAssert_and_SoftAssert {
	
	@Test
	public void hardAssert()
	{
		System.out.println(" this is HardAssert 1 ");
		Assert.assertTrue(true);
		
		System.out.println("this is HardAssert 2");
		
		Assert.assertTrue(false);
		
		System.out.println("this is HardAssert 3");
		Assert.assertTrue(true);
	}
	
	@Test
	public void SoftAssert()
	{
		SoftAssert softassert=new SoftAssert();
		
		System.out.println();
		softassert.assertTrue(true);
		
		System.out.println();
		softassert.assertTrue(false);
		
		System.out.println();
		softassert.assertTrue(true);
		
		softassert.assertAll();
	}
	

}
