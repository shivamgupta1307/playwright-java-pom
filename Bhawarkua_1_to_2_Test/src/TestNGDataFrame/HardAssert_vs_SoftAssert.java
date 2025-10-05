package TestNGDataFrame;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssert_vs_SoftAssert {

	@Test
	public void hardassert() {
		System.out.println("This is hardassert case1");
		Assert.assertTrue(true);

		System.out.println("This is hardassert case2");
		Assert.assertTrue(false);

		System.out.println("This is hardassert case3");
		Assert.assertTrue(true);
	}

	@Test
	public void softassert() {
		SoftAssert softassert = new SoftAssert();

		System.out.println("This is Softassert case1");
		softassert.assertTrue(true);

		System.out.println("This is Softassert case2");
		softassert.assertTrue(false);

		System.out.println("This is Softassert case3");
		softassert.assertTrue(true);

		softassert.assertAll();

	}

}
