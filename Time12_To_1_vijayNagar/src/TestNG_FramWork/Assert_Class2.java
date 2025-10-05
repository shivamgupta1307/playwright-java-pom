package TestNG_FramWork;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert_Class2 {
	
	@Test
	public void softAssert()
	{
		SoftAssert softassert=new SoftAssert();
		
		int a=20;
		int b=30;
		System.out.println(a+b);
		softassert.assertEquals(a, b);
		
		boolean a1=2<3;
		boolean a2=2>3;
		softassert.assertEquals(a1!= a2,"2 can not greater then 3");
		
		softassert.assertAll();
		
	}

}
