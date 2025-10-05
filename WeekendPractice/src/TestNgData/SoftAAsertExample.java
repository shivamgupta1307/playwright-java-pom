package TestNgData;

import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class SoftAAsertExample {
	
	

	@Test
	public void Validation()
	{SoftAssert softaasert=new SoftAssert();
		
		int i=20;
		int j=25;
		System.out.println("Sum is "+(i+j));
		 softaasert.assertTrue(true);
		 
		 boolean b1=1<2;
		 boolean b2=2>3;
		 softaasert.assertEquals(b1, b2, "b2 is a worand statment");
		 softaasert.assertAll();
	}
	
}
