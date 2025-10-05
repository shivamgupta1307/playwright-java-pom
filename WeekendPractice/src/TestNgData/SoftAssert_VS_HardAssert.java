package TestNgData;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert_VS_HardAssert {
	
	@Test
	private void HardAssertLogic() {
		
		System.out.println("This is my first hardassert statment ");
		Assert.assertTrue(true);
		
		System.out.println("This is my second hardassert statment");
		Assert.assertTrue(false);
		
		System.out.println("This is my thread hardassert statment");
		Assert.assertTrue(true);

	}
	@Test
	public void SoftAssertLogic()
	{
		SoftAssert softassert=new SoftAssert();
		
		System.out.println("This is my first softassert statment");
		softassert.assertTrue(true);
		
		System.out.println("This is my Second softassert statment");
		softassert.assertTrue(false);
		
		System.out.println("This is my thread softassert statment");
		softassert.assertTrue(true);
		
		softassert.assertAll();
	}

}
