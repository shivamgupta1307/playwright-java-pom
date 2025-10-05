package KeywordDriven1;

import org.testng.annotations.Test;

public class DriverScript {
	
	
	public static void main(String args[]) throws Exception
	{   
		String spath="C:\\Users\\shivam gupta\\OneDrive\\Desktop\\KeyWord.xlsx";
		ExcelUtils .setExcelFile(spath,"Sheet1");
		
		for(int row=1;row<=7;row++)
		{
			String aActionKeyword=ExcelUtils.getCellData(row, 0);
			if(aActionKeyword.equals("openBrowser"))
			{
				ActionKeyword.openBrowser();
			}
			else if(aActionKeyword.equals("navigate"))
			{
				ActionKeyword.navigate();
			}
			else if(aActionKeyword.equals("clickSighin"))
			{
				ActionKeyword.clickSighin();
			}
			else if(aActionKeyword.equals("inputUsername"))
			{
				ActionKeyword.inputUsername();
			}
			else if(aActionKeyword.equals("inputPass"))
			{
				ActionKeyword.inputPass();
			}
			else if(aActionKeyword.equals("clickNext"))
			{
				ActionKeyword.clickNext();
			}
			else if(aActionKeyword.equals("clickLogOut"))
			{
				ActionKeyword.clickLogOut();
			}
			
		}
		
	}

}
