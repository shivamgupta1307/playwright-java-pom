package TestNgData;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PagalDewana {
	
	@Test
	public void  caseA()
	{SoftAssert softassert=new SoftAssert();//Object Creat
	   int a=20,b=30;
	   System.out.println("Sum data="+(a+b));
	   softassert.assertTrue(true);//Verification Points
		
		
	
   
	   boolean b1=1<2;
	   boolean b2=2>3;
	  softassert.assertEquals(b2 ,b1," br is worng data");
	   softassert.assertAll();
   }
}
