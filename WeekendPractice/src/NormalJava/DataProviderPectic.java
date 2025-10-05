package NormalJava;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;

public class DataProviderPectic {
	@DataProvider
	public Object[][]getdata(Method name)
	{
		System.out.println("Test case which has the method is: "+name.getName());
		
		Object [][]data=new Object[3][4];
		
		data[0][0]="Username1";
		data[0][1]=101;
		data[0][2]="shivam1307@gmail.com";
		data[0][3]=75668188;
		
		data[1][0]="Username2";
		data[1][1]=102;
		data[1][2]="somu1307@gmail.com";
		data[1][3]=75668177;
		
		data[2][0]="Username3";
		data[2][1]=103;
		data[2][2]="pavas123@gmail.com";
		data[2][3]=75668166;
		
		return data;
	}

}
