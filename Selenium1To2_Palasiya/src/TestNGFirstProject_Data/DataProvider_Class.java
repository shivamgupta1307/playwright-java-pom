package TestNGFirstProject_Data;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_Class {
	
	@Test(dataProvider="getdata")
	public void catchData(String name,String id,String mobile,String desig)
	{
		
	}
	
	
	@DataProvider

	public Object getdata()
			{
		Object data[][]=new Object[3][4];
		    
		data[0][0]="Shivamgupta";
		data[0][1]="scs103";
		data[0][2]="75668188";
		data[0][3]="tester";
		
		data[1][0]="Pavas";
		data[1][1]="scs104";
		data[1][2]="75889944";
		data[1][3]="java";
		
		data[2][0]="Neha";
		data[2][1]="scs105";
		data[2][2]="98935274";
		data[2][3]="python";
		
				return data;
		
			}

}
