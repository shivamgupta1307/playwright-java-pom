package Multiple_DataProviders;

import org.testng.annotations.DataProvider;

public class Data {
	
	@DataProvider(name="Ninjadata")
	public static Object[][]ninjaDatasupply()
	{
		Object[][]data = {{"seleniumpanda@gmail.com","Selenium@123"},
		                 {"seleniumpanda1@gmail.com","Selenium@123"},
		                 {"seleniumpanda2@gmail.com","Selenium@123"},
		                 {"seleniumpanda3@gmail.com","Selenium@123"}};
			return data;
		
	}
	
	@DataProvider(name="Eroomrent")
	public static Object[][]EroomrentDatasupply()
	{
		Object[][]data= {{"gaganpreetkaur190994@gmail.com","AGAMSINGH"},
				          {"nitinjatav@gmail.com","12345678"}};
		return data;
	}

}
