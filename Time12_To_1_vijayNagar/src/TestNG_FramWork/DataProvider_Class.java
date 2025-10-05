package TestNG_FramWork;

import org.testng.annotations.*;

public class DataProvider_Class {

	@Test(dataProvider = "getdata",dataProviderClass=Class_2.class)//step=3
	public void maxdata1(String name, String Suj, int rollno, int mobileNo)//step=4 
	{

	}
	
	@Test(dataProvider = "getdata",dataProviderClass=Class_2.class)
	public void maxdata2(String name, String Suj, int rollno, int mobileNo) {

	}
	@Test(dataProvider = "getdata",dataProviderClass=Class_2.class)
	public void maxdata3(String name, String Suj, int rollno, int mobileNo) {

	}
     
	
	

}
