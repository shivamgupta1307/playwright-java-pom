package TestNG_Class;

import org.testng.annotations.DataProvider;

public class DataClass {
	
	
	@DataProvider
	public Object getdata()
	{
		
		Object data[][]= {{"nitinjatav@gmail.com","12345678"},
				          {"ajay333silky@gmail.com","Ajay@22396"}};
		
		
		return data;
		
	}

}
