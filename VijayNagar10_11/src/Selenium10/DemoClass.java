package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoClass {
	
	@Test
	public void caseA()
	{
		SoftAssert softassert=new SoftAssert();
	
		int i=20,j=30;
		System.out.println("Sum is "+(i+j));
	    softassert.assertTrue(true);	
	
	
		boolean b1=1<2;
		boolean b2=2>3;
		softassert.assertEquals(b2,b1,"b2 is worng statment");
		softassert.assertAll();
		
	}
     
}
