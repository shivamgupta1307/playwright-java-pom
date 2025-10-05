package DataProviderClass;

import org.testng.annotations.Test;

public class MulltiCalldata {

	@Test(priority=1,dataProviderClass=FitstDatapro.class,dataProvider="getdata")
	public void dataprovider1(String name,int I_d,String gmail,int Mobile)
	{
		
	}
	@Test(priority=1,dataProviderClass=FitstDatapro.class,dataProvider="getdata")
	public void dataprovider2(String name,int I_d,String gmail,int Mobile)
	{
		
	}
	@Test(priority=1,dataProviderClass=FitstDatapro.class,dataProvider="getdata")
	public void dataprovider3(String name,int I_d,String gmail,int Mobile)
	{
		
	}
	@Test(priority=1,dataProviderClass=FitstDatapro.class,dataProvider="getdata")
	public void dataprovider4(String name,int I_d,String gmail,int Mobile)
	{
		
	}
	
	
}
