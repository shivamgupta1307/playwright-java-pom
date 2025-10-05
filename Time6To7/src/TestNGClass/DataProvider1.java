package TestNGClass;

import org.testng.annotations.*;

public class DataProvider1 {

	@Test(dataProvider="getData")//(Step=3)
	
	public void dataprovider(String name,int ID,String Email,int mobile)//(Step=4)
	{
		
	}
	//(Step=1)
    @DataProvider
    //(Step=2)
	public Object [][]getData()
	{
		Object [][]data=new Object[3][4];
		
		data[0][0]="Kinjal";
		data[0][1]=101;
		data[0][2]="kinjal@123gmail.com";
		data[0][3]=75668899;
		
		data[1][0]="Ajay";
		data[1][1]=102;
		data[1][2]="Ajay@124gmail.com";
		data[1][3]=75665577;
		
		data[2][0]="Pavas";
		data[2][1]=103;
		data[2][2]="Pavas@123gmail.com";
		data[2][3]=98935688;
				
		
		return data;
	}
	
}

