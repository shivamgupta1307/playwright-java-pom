package TestNGFirstProject_Data;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssert_Vs_SoftAssert {
	
	@Test
	public void Hardassert()
	{
		System.out.println("This is Hardassert tc1");
		Assert.assertTrue(true);
		
		System.out.println("This is Hardassert tc2");
		Assert.assertTrue(false);
		
		System.out.println("This is Hardassert tc3");
		Assert.assertTrue(true);
		
	}
	
	@Test
	public void Softassert()
	{
		
		SoftAssert Object=new SoftAssert();
		System.out.println("This is SoftAssert testcase1");
		Object.assertTrue(true);
		
		System.out.println("This is SoftAssert testcase2");
		Object.assertTrue(false);
		Object.fail();
		System.out.println("This is SoftAssert testcase3");
		Object.assertTrue(true);
		
		Object.assertAll();
	}

}
