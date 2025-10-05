package TestNGDataFrame;

import org.testng.annotations.*;

public class DataProvider_Class {
	
	
	@Test(dataProvider="getdata")
	public void accessData(String name,String sub,String number,String email)
	{
		
	}
	
	
	@DataProvider
	public Object getdata()
	{
	 Object [][]data=new Object[3][4];
	     
	 data[0][0]="sumit";
	 data[0][1]="java";
	 data[0][2]="75884455";
	 data[0][3]="sumit@123gmail.com";
	 
	 data[1][0]="abhijeet";
	 data[1][1]="testing";
	 data[1][2]="99885236";
	 data[1][3]="abhi@789gmail.com";
	 
	 data[2][0]="neha";
	 data[2][1]="python";
	 data[2][2]="75335213";
	 data[2][3]="neha@456gmail.com";
	 
	 return data;
	 
				
	}

}
