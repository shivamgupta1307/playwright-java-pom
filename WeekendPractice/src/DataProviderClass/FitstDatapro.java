package DataProviderClass;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FitstDatapro {
  
	
	
	@DataProvider
	public Object [][]getdata(Method name)
	{
		Object [][]data=new Object[3][4];
		
		data[0][0]="Username1";
	    data[0][1]=101;
	    data[0][2]="Shivam1307$gmail.com";
	    data[0][3]=756681;
	    
	    data[1][0]="Username2";
	    data[1][1]=102;
	    data[1][2]="Somu1307$gmail.com";
	    data[1][3]=756655;
	    
	    data[2][0]="Username3";
	    data[2][1]=103;
	    data[2][2]="Pavas123$gmail.com";
	    data[2][3]=756644;
	    
		return data;
		
	}
	
	
	
	
}
