package TestNG_Class;

import org.testng.annotations.*;

public class DataProvider1 
{
	
    @Test(priority=1,dataProvider="getdata")
    public void maxdata(String name,int id,int mobile,String email )
    {
    	
    }
    
    @Test(priority=2,dataProvider="getdata")
    public void maxdata1(String name,int id,int mobile,String email )
    {
    	
    }
    @Test(priority=3,dataProvider="getdata")
    public void maxdata2(String name,int id,int mobile,String email )
    {
    	
    }@Test(priority=4,dataProvider="getdata")
    public void maxdata3(String name,int id,int mobile,String email )
    {
    	
    }

	@DataProvider
	public Object[][] getdata()
	{
     
	Object [][]data=new Object[3][4];
     
     data[0][0]="pavas";
     data[0][1]=101;
     data[0][2]=982774274;
     data[0][3]="Pavas@1307gmail.com";
     
     data[1][0]="Hitesh";
     data[1][1]=102;
     data[1][2]=756681882;
     data[1][3]="hitesh@123gmail.com";
     
     data[2][0]="Bhupe";
     data[2][1]=103;
     data[2][2]=9893532;
     data[2][3]="Bhupe@234gmail.com";

     return data;
	}
	
}	


