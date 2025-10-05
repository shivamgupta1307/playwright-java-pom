package TestNGFramWork;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProMultti {
	
	
	
	@DataProvider()
	public Object[][]getData()
	{
	  Object[][]data=new Object[3][4];
	    data[0][0]="Username1";
		data[0][1]=101;
		data[0][2]="shivamgupta@gmail.com";
		data[0][3]=9893125;
		
		data[1][0]="Username2";
		data[1][1]=102;
		data[1][2]="shivamgupta@gmail.com";
		data[1][3]=9893125;
		
		data[2][0]="Username3";
		data[2][1]=103;
		data[2][2]="shivamgupta@gmail.com";
		data[2][3]=9893125;
	  
	  
	  
	  return data;
	
		
	}

}
