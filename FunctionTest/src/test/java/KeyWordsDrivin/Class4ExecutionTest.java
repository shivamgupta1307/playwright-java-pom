package KeyWordsDrivin;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class Class4ExecutionTest {
	
	
	public static void main(String[] args) throws IOException, Exception, IllegalArgumentException, InvocationTargetException

	{

		Class3ReadExcelSheet rs = new Class3ReadExcelSheet();

	rs.DemoFile(4);

	Class2Action_keyword k = new Class2Action_keyword();

	k.openBrowser();

	k.navigate();

	k.clickSignIn_h();

	k.enterEmail();

	k.enterPassword();

	k.clickSignIn();

	k.verifyUserName();

	k.logout();

	k.verifySignBtn();

	k.closeBrowser();

	System.out.println("Test executed successfully");

	}

	

}
