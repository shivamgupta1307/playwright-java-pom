package TestNG_TestData;

import org.testng.annotations.DataProvider;

public class TestData {
	
	
	@DataProvider
	 public Object  getdata ()
	{
		Object data[][]= {{"chaudadeeksha@gmail.com","dc14116209"},
				       {"gaganpreetkaur190994@gmail.com","AGAMSINGH"},
		                  {"Wankhedeneha09@gmail.com","Neha@2000"}};
		
		
		return data;
		
	}

}
