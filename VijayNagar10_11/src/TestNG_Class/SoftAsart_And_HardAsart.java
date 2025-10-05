package TestNG_Class;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsart_And_HardAsart {
	SoftAssert softassert = new SoftAssert();
	@Test
	
	public void HardAsart() {
		
       System.out.println("this is Hardassert case1");
       Assert.assertTrue(true);
     
       System.out.println("this is Hardassert case2");
       Assert.assertTrue(false);
       
       System.out.println("this is Hardassert case3");
       Assert.assertTrue(true);
       
      
	}
	
	@Test
	public void softAssert()
	{
		System.out.println("this is softassert case1");
	       Assert.assertTrue(true);
	       
	       System.out.println("this is softassert case2");
	       
	       Assert.assertTrue(false);
	       
	       
	       System.out.println("this is softassert case3");
	       Assert.assertTrue(true);
	       softassert.assertAll();
	
	}
}
