package TestNgData;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
	
	@Test(dataProvider="getData")
	public void MaxData(String name,int i_d,String mail,int mobile)
	{
		
	}
	
	@DataProvider
	
	public Object[][]getData(Method name)
	{System.out.println("Test Case which has the method is: "+name.getName());
		Object[][]data=new Object[3][4];
	data[0][0]="Username1";
	data[0][1]=101;
	data[0][2]="shivamgupta@gmail.com";
	data[0][3]=9893125;
	
	data[1][0]="Username2";
	data[1][1]=102;
	data[1][2]="somugupta1307@gmail.com";
	data[1][3]=9425168;
	
	data[2][0]="Username3";
	data[2][1]=103;
	data[2][2]="vijaynagar@indore.com";
	data[2][3]=97134097;
		
		
		
		return data;
		
	}

}
