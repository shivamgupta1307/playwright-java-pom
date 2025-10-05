package TestNgData;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvidetTestNg {
	
	@Test(dataProvider="getdata")
	public void DataMatrix(String Username,String Password,int mobile,String Browser)
	{
		
		
	}

	@DataProvider
	public Object[][]getdata()
	{
		Object[][] data=new Object[3][4];
		
		data[0][0]="Username";
		data[0][1]="Password";
		data[0][2]=756681;
		data[0][3]="Mozila";
		
		data[1][0]="Username1";
		data[1][1]="Password1";
		data[1][2]=930021;
		data[1][3]="Chrome";
		
		data[2][0]="Username2";
		data[2][1]="Password2";
		data[2][2]=942516;
		data[2][3]="OperaMoni";
		
		return data;
	}
}
