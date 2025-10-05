package Hybrid_Automation_Framework;

public class DriverScript_RUN_Class {

	public static void main(String[] args) throws Exception {

		String spath="C:\\Users\\shivam gupta\\OneDrive\\Desktop\\KeyWord_Hybrid.xlsx";
		ExcelUtils_Class2 .setExcelFile(spath,"Sheet1");
		
		for(int row=1;row<=7;row++)
		{
			String aActionKeyword=ExcelUtils_Class2.getCellData(row, 0);
			String aTestdata=ExcelUtils_Class2.getCellData(row, 1);
			if(aActionKeyword.equals("openBrowser"))
			{
				ActionKey_Class1.openBrowser();
			}
			else if(aActionKeyword.equals("navigate"))
			{
				ActionKey_Class1.navigate(aTestdata);
			}
			else if(aActionKeyword.equals("clickSignin"))
			{
				ActionKey_Class1.clickSignin();
			}
			else if(aActionKeyword.equals("inputUsername"))
			{
				ActionKey_Class1.inputUsername(aTestdata);
			}
			else if(aActionKeyword.equals("inputPass"))
			{
				ActionKey_Class1.inputPass(aTestdata);
			}
			else if(aActionKeyword.equals("inputNext"))
			{
				ActionKey_Class1.inputNext();
			}
			else if(aActionKeyword.equals("InputLogout"))
			{
				ActionKey_Class1.InputLogout();
			}

		

	}

	}
	}
