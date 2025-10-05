package TestNG_TestData;

import org.testng.annotations.*;

public class Dataprovider {
	
	
	@Test(dataProvider="getdata")
	public void dataprovider(String name,int id,int mobile,String email)
	{
		
	}

	@DataProvider
      public Object getdata()
      {
		Object data[][]=new Object[3][4];
		data[0][0]="shivam";
		data[0][1]=101;
		data[0][2]=756681880;
		data[0][3]="shivam128@gmail.com";
		
		data[1][0]="vansh";
		data[1][1]=102;
		data[1][2]=7896235;
		data[1][3]="vansh123@gmail.com";
		
		data[2][0]="deepak";
		data[2][1]=103;
		data[2][2]=94251680;
		data[2][3]="deepak456@gmail.com";
		
		return data;
	
      }
}
